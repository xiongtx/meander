(ns meander.macroexpansion-perf-test
  (:require [clojure.test :refer :all]
            [meander.epsilon :as m]))

(def match-form
  "The quoted form to eval. Uses meander.epsilon/match directly
  since m/match won't resolve inside a quoted form."
  '(meander.epsilon/match {:a {:a "a"}
                           :b nil
                           :c {:c "c"}
                           :d nil
                           :e {:e "e"}
                           :f nil
                           :g {:g "g"}
                           :h nil
                           :i {:i "i"}
                           :j nil
                           :k {:k "k"}}
     {:a (m/or (m/and nil ?a) {:a ?a})
      :b (m/or (m/and nil ?b) {:b ?b})
      :c (m/or (m/and nil ?c) {:c ?c})
      :d (m/or (m/and nil ?d) {:d ?d})
      :e (m/or (m/and nil ?e) {:e ?e})
      :f (m/or (m/and nil ?f) {:f ?f})
      :g (m/or (m/and nil ?g) {:g ?g})
      :h (m/or (m/and nil ?h) {:h ?h})
      :i (m/or (m/and nil ?i) {:i ?i})
      :j (m/or (m/and nil ?j) {:j ?j})
      :k (m/or (m/and nil ?k) {:k ?k})}
     [?a ?b ?c ?d ?e ?f ?g ?h ?i ?j ?k]))

(deftest compilation-perf-test
  (let [t-start (System/nanoTime)
        result (binding [*ns* (the-ns 'meander.macroexpansion-perf-test)]
                 (eval match-form))
        elapsed-ms (/ (- (System/nanoTime) t-start) 1e6)]
    (println (format "Compilation time (macroexpansion + bytecode): %.1f ms" elapsed-ms))
    (is (= result ["a" nil "c" nil "e" nil "g" nil "i" nil "k"]))
    (is (< elapsed-ms 100) "Compilation should complete in under 100ms")))
