(ns advent-of-code-mx-26.puzzle-2
  (:require
    [clojure.string :as str])
  (:require [advent-of-code-mx-26.puzzle-1] as p1))

(comment
  (def path ["r" "o" "y" "g" "b" "v"])

  (def vector-str (map vector "holachau"))

  (defn string-to-pair-vector [s]
    (mapv #(apply str %) (partition 2 1 s))
    )
  (def vector-pair-string (string-to-pair-vector "holamundo"))

  vector-pair-string

  (defn fetch-input-file
        "Fetch input from an file name" [file-name]
        (->> (slurp file-name)
             (str/split-lines)
             (remove str/blank?)
             (str/join)
        ))
  (def puzzle2-input-file-name "/tmp/input2.txt")
  (def input-p2 (fetch-input-file puzzle2-input-file-name))

  (str input-p2)

  (defn make-pair-path [input-str-path]
    (apply conj [(str "r" (get input-str-path 0))] (string-to-pair-vector input-str-path))
    )
  (def input-path-steps (make-pair-path input-p2))

  input-path-steps

  (count input-path-steps)

  (def index-of (zipmap path (range (count path)))) ;to reduce access to vector index performance
  (def path-distances
    (into {} (for [x1 path x2 path
        :let [
              index-distant (- (index-of x2) (index-of x1))
              dist (if (<= index-distant 0) (+ (count path) index-distant) index-distant)]
        ] [(str x1 x2) dist]
        )))
  path-distances


  (reduce #(+ %1 (get path-distances %2)) 0 input-path-steps)

  ; Now I have to sort input string path to maximize it
  (def index-of-plus (update index-of "r" + 6))
  index-of-plus

  (def sorted-maximize-input (apply str (sort #(compare (get index-of-plus (str %2)) (get index-of-plus (str %1))) input-p2) ))

  (count sorted-maximize-input)
  (def sorted-maximize-input-steps (make-pair-path sorted-maximize-input))

  (reduce #(+ %1 (get path-distances %2)) 0 sorted-maximize-input-steps)

)