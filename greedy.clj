(defn multiple? [x]
  (or (zero? (mod x 3))
      (zero? (mod x 5))
      (zero? (mod x 7))))

(defn eager-multiples-up-to [n]
  (loop [i 1
         acc []]
    (if (> i n)
      acc
      (recur (inc i)
             (if (multiple? i)
               (conj acc i)
               acc)))))

(let [n (Long/parseLong (read-line))]
  (println (eager-multiples-up-to n)))