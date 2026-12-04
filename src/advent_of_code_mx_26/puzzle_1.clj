(ns advent-of-code-mx-26.puzzle-1
  (:require
    [clojure.string :as str]))

(comment
  (require '[clojure.string :as str])

  (defn fetch-input-url
    "Fetch numbers input from an url" [url]
    (->> (slurp url)
         (str/split-lines)
         (remove str/blank?)
         (map parse-long))
    )

  (defn fetch-input-file
      "Fetch numbers input from an file name" [file-name]
      (->> (slurp file-name)
           (str/split-lines)
           (remove str/blank?)
           (map parse-long))
      )
  (defn map-frequencies
    "Count elements from a list of numbers"
    [ids]
    (frequencies ids)
    )

   (def v (fetch-input-file "/tmp/input-puzzle1.txt" ))
   (reduce * (keys (take 3 (sort-by last > (map-frequencies v)))))
   (reduce * (keys (take 3 (sort-by last < (map-frequencies v)))))


)