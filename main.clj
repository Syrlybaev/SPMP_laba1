(defn multiple? [x]
  (or (zero? (mod x 3))
      (zero? (mod x 5))
      (zero? (mod x 7))))

(def lazy-multiples
  (filter multiple? (iterate inc 1)))

;; (println "Введите N:")
(let [n (Long/parseLong (read-line))]
  ;; (println (str "Числа до " n ", кратные 3, 5 или 7:"))
  (println (take-while #(<= % n) lazy-multiples)))


 ;; clojure main.clj

