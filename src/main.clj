(ns main
  (:require [xml]
            [clojure.walk]
            [clojure.edn]
            [clojure.math]))

(println "Hello World!")

(defn dynamic-content [hiccup]
  (clojure.walk/postwalk (fn [x] (cond
                                   (and (seq? x) (= (first x) 'eval))
                                   (eval (second x))
                                   (and (seq? x) (= (first x) 'def))
                                   (do (eval x) nil)
                                   :else
                                   x))
                         hiccup))

(do
  (-> "examples/Brief/Brief.edn" slurp clojure.edn/read-string
      dynamic-content
      (xml/hiccup->xml-file "examples/Brief/Brief.edn.xml"))
  
  (-> "scripts/xmltofo.edn" slurp clojure.edn/read-string 
      (xml/hiccup->xml-file "examples/Brief/xmltofo.edn.xslt"))

  (xml/transform-xml "examples/Brief/Brief.edn.xml" "examples/Brief/xmltofo.edn.xslt" "examples/Brief/Brief.edn.fo")
  (xml/fo->pdf "examples/Brief/Brief.edn.fo" "examples/Brief/Brief.pdf"))