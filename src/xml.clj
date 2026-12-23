(ns xml
  (:require [clojure.data.xml :as xml]
            [clojure.walk :as walk])
  (:import [net.sf.saxon.s9api Processor]
           [javax.xml.transform.stream StreamSource]
           [java.io File FileOutputStream]
           [org.apache.fop.apps FopFactory MimeConstants]
           [javax.xml.transform TransformerFactory]
           [javax.xml.transform.stream StreamSource]
           [javax.xml.transform.sax SAXResult]))

(defn hiccup->xml-file [hiccup file-name]
  (with-open [out-file (java.io.FileWriter. file-name)]
    (xml/emit (xml/sexp-as-element hiccup) out-file)))

(defn transform-xml [xml-file xslt-file output-file]
  (let [processor   (Processor. false)
        compiler    (.newXsltCompiler processor)
        stylesheet  (StreamSource. (File. xslt-file))
        executable  (.compile compiler stylesheet)
        transformer (.load executable)
        source      (StreamSource. (File. xml-file))
        serializer  (.newSerializer processor (File. output-file))]
    (.setSource transformer source)
    (.setDestination transformer serializer)
    (.transform transformer)))

(def fop-factory
  (FopFactory/newInstance
   (.toURI (File. "."))))

(defn fo->pdf [fo-file-name pdf-file-name]
  (with-open [output (FileOutputStream. pdf-file-name)]
    (let [fop (.newFop fop-factory MimeConstants/MIME_PDF output)
          transformer (.newTransformer (TransformerFactory/newInstance))
          source (StreamSource. (File. fo-file-name))
          result (SAXResult. (.getDefaultHandler fop))]
      (.transform transformer source result))))