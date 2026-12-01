(ns music.core
  (:gen-class))


(defn -main
  "I don't do a whole lot ... yet."
  [& args]
  (println "Hello, World!"))

(defn create-review
  [artist title year rating review]
  {:artist artist
   :title title
   :year year
   :rating rating
   :review review})

 (defn create-playlist
   [playlist-name]
   {:name playlist-name
    :songs []})

(defn add-song-to-playlist
  [playlist song]
  (update playlist :songs conj song))

(defn song-count
  [playlist]
  (count (:songs playlist)))

 (defn search-by-artist
   [reviews artist-name]
   (filter (fn [review] (= (:artist review) artist-name)) reviews))

 (defn filter-high-ratings
    [reviews min-rating]
    (filter (fn [review] (>= (:rating review) min-rating)) reviews))

  (defn calculate-average-rating
    [reviews]
    (if (empty? reviews)
      0
      (/ (reduce + (map :rating reviews))
         (count reviews))))

(defn top-rated-reviews
  [reviews n]
  (take n (sort-by :rating > reviews)))

(defn group-reviews-by-artist
  [reviews]
  (group-by :artist reviews))

(defn remove-song-from-playlist
  [playlist song]
  (update playlist :songs (fn [songs] (vec (remove #(= % song) songs)))))

(defn recent-reviews
  [reviews from-year]
  (filter (fn [review] (>= (:year review) from-year)) reviews))

(defn playlist-contains-song?
  [playlist song]
  (boolean (some #(= % song) (:songs playlist))))

(defn add-tag-to-review
  [review tag]
  (update review :tags (fn [tags] (conj (or tags []) tag))))