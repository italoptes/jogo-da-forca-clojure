(ns jogo-da-forca.core
  (:require [clojure.string :as str]))

;; --- Lógica de Dados ---

(defn criar-jogo [palavra]
  {:palavra (str/upper-case palavra)
   :chutes #{}
   :limite 6})

(defn exibir-palavra [{:keys [palavra chutes]}]
  (->> palavra
       (map #(if (contains? chutes %) % "_"))
       (str/join " ")))

(defn contar-erros [{:keys [palavra chutes]}]
  (let [letras (set palavra)]
    (count (filter #(not (contains? letras %)) chutes))))

(defn venceu? [{:keys [palavra chutes]}]
  (every? (fn [letra] (contains? chutes letra)) (set palavra)))

;; --- Loop de Interface (I/O) ---

(defn jogar [estado]
  (let [erros (contar-erros estado)
        desenho-palavra (exibir-palavra estado)]
    
    (println "\nPalavra:" desenho-palavra)
    (println "Erros:" erros "/" (:limite estado) "| Chutes:" (:chutes estado))

    (cond
      (venceu? estado) (println "✨ Parabéns! Você salvou o Clojurer!")
      (>= erros (:limite estado)) (println "💀 Game Over! A palavra era:" (:palavra estado))
      
      :else
      (do
        (print "Chute uma letra: ") (flush)
        (let [entrada (str/upper-case (read-line))
              letra (first entrada)]
          (if (nil? letra)
            (recur estado)
            (recur (update estado :chutes conj letra))))))))

;; Iniciar o jogo
(jogar (criar-jogo "TACITO"))
