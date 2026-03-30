(load-file "lazy.clj")
(load-file "greedy.clj")

(defn parse-n []
  (if-let [arg (first *command-line-args*)]
    (Long/parseLong arg)
    1000000))

(defn timed [f]
  (let [start (System/nanoTime)
        value (f)
        finish (System/nanoTime)]
    {:value value
     :ms (/ (- finish start) 1000000.0)}))

(let [n (parse-n)
      preview-size 20
      lazy-prefix (timed #(doall (take preview-size lazy-multiples)))
      eager-prefix (timed #(doall (take preview-size (eager-up-to n))))
      lazy-full (timed #(count (lazy-up-to n)))
      eager-full (timed #(count (eager-up-to n)))]
  (println (str "N = " n))
  (println)
  (println "Lazy first 20:")
  (println (:value lazy-prefix))
  (println)
  (println "Eager first 20:")
  (println (:value eager-prefix))
  (println)
  (println (str "Same prefix: " (= (:value lazy-prefix) (:value eager-prefix))))
  (println)
  (println "First 20 benchmark")
  (println (format "Lazy time: %.3f ms" (:ms lazy-prefix)))
  (println (format "Eager time: %.3f ms" (:ms eager-prefix)))
  (println)
  (println "Full up to N benchmark")
  (println (str "Lazy count: " (:value lazy-full)))
  (println (format "Lazy time: %.3f ms" (:ms lazy-full)))
  (println (str "Eager count: " (:value eager-full)))
  (println (format "Eager time: %.3f ms" (:ms eager-full))))


;; clojure main.clj 100000

;; clojure main.clj 1000000