(defn multiple? [x]
  (or (zero? (mod x 3))
      (zero? (mod x 5))
      (zero? (mod x 7))))

(def lazy-multiples
  (filter multiple? (iterate inc 1))) ; бесконечная ленивая последовательность

(let [n (Long/parseLong (read-line))]
  (println "Первые 10 элементов последовательности:")
  (println (take 10 lazy-multiples))
  (println (str "Элементы, не превышающие " n ":"))
  (println (take-while #(<= % n) lazy-multiples)))