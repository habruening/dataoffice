(ns main
  (:require xml))


(println "Hello World!")

(xml/hiccup->xml-file (->> *command-line-args* first slurp edn/read-string
                           (walk/postwalk (fn [x] (cond
                                                    (and (seq? x) (= (first x) 'eval))
                                                    (eval (second x))
                                                    (and (seq? x) (= (first x) 'def))
                                                    (do (eval x) nil)
                                                    :else
                                                    x))))
                      (second *command-line-args*))
