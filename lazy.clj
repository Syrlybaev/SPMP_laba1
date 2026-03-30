(defn multiple? [x]
  (or (zero? (mod x 3))
      (zero? (mod x 5))
      (zero? (mod x 7))))

(def lazy-multiples
  (filter multiple? (iterate inc 1)))

(defn lazy-up-to [n]
  (take-while #(<= % n) lazy-multiples))