(ns advent-of-code-mx-26.puzzle-3
  (:require
    [clojure.string :as str]))

(defn fetch-input-file
        "Fetch input from an file name" [file-name]
        (->> (slurp file-name)
             (str/split-lines)
             (remove str/blank?)
        ))

(defn parse-matrix [text]
  (mapv vec text))
(def filename "/tmp/input3.txt")

(def input3 (fetch-input-file filename))

(def grid (parse-matrix input3))

grid

(defn grid-cells [grid]
  (->> grid
       (map-indexed
       (fn [y row]
        (map-indexed
          (fn [x value]
            {:x x :y y :value value}) row)))
  (into [] cat)))
(def cells (grid-cells grid))
(take 10 cells)

(defn find-cell [cells x y]
  (some (fn [cell]
          (when (and (= x (:x cell))
                     (= y (:y cell)))
                     (:value cell)))
          cells))

(find-cell cells 14 4)


(def cells-processed (filter #(= "#" (str (:value %))) cells))
(take 5 cells-processed)

(def points
  (into #{}
        (for [{:keys [x y value]} cells
              :when (= value \#)]
          [x y])))
points


(defn squares-points [points]
   (for [[x1 y1] points
            [x2 y2] points
         :when (and (= y1 y2) (< x1 x2))
         :let [size (- x2 x1)
                bottom-y (+ y1 size)
                bottom-left [x1 bottom-y]
                bottom-right [x2 bottom-y]]
         :when (and (contains? points bottom-left)
         (contains? points bottom-right))]
     [[x1 y1] [x2 y2] bottom-left bottom-right])
  )

(def every-square (squares-points points))
; firt answer:
(def counts (count every-square))


;second
(defn squares-rotated-points [points]
  (into #{}
   (for [[x1 y1] points
            [x2 y2] points
         :when (not= [x1 y1] [x2 y2])
         :let [dx (- x2 x1)
                dy (- y2 y1)
                rotatedp1 [(+ (* -1 dy) x1) (+ y1 dx) ]
                rotatedp2 [(+ (* -1 dy) x2) (+ y2 dx) ]]
         :when (and (contains? points rotatedp1)
         (contains? points rotatedp2))]
     #{[x1 y1] [x2 y2] rotatedp1 rotatedp2 }))
  )

squares-rotated-points points

(def every-rotated-square (squares-rotated-points points))

(def rotated-count (count every-rotated-square))

rotated-count

