(ns advent-of-code-mx-26.main-test
  (:require
   [clojure.test :refer [deftest is]]
   [advent-of-code-mx-26.main :as main]))

(deftest main-test
  (is (= 0 (main/-main))))
