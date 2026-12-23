(ns xml
  (:require [clojure.data.xml :as xml]
            [clojure.walk :as walk]))

(defn hiccup->xml-file [hiccup file-name]
  (with-open [out-file (java.io.FileWriter. file-name)]
    (xml/emit (xml/sexp-as-element hiccup) out-file)))
