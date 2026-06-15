package bookstoread;

import java.time.Year;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Représente une bibliothèque contenant plusieurs livres.
 *
 * Cette classe permet :
 * - d'ajouter des livres
 * - de consulter les livres
 * - de les trier
 * - de les regrouper selon différents critères
 */
public class BookShelf {

    // Liste interne contenant les livres
    private final List<Book> books = new ArrayList<>();

    /**
     * Retourne une vue non modifiable de la liste des livres.
     *
     * Cela empêche le client de modifier directement
     * le contenu de la bibliothèque.
     *
     * @return liste non modifiable de livres
     */
    public List<Book> books() {
        return Collections.unmodifiableList(books);
    }

    /**
     * Ajoute un ou plusieurs livres à la bibliothèque.
     *
     * @param booksToAdd livres à ajouter
     */
    public void add(Book... booksToAdd) {
        books.addAll(List.of(booksToAdd));
    }

    /**
     * Trie les livres selon leur ordre naturel.
     * L'ordre naturel est défini dans Book.compareTo().
     *
     * @return nouvelle liste triée
     */
    public List<Book> arrange() {
        return arrange(Comparator.naturalOrder());
    }

    /**
     * Trie les livres selon un critère fourni par l'utilisateur.
     *
     * @param criteria comparateur utilisé pour le tri
     * @return nouvelle liste triée
     */
    public List<Book> arrange(Comparator<Book> criteria) {
        return books.stream()
                .sorted(criteria)
                .collect(Collectors.toList());
    }

    /**
     * Regroupe les livres selon leur année de publication.
     *
     * @return Map dont la clé est l'année de publication
     */
    public Map<Year, List<Book>> groupByPublicationYear() {
        return this.groupBy(book ->
                Year.of(book.getPublishedOn().getYear()));
    }

    /**
     * Méthode générique permettant de regrouper les livres
     * selon n'importe quel critère.
     *
     * Exemples :
     * - auteur
     * - année de publication
     * - première lettre du titre
     *
     * @param fx fonction définissant la clé de regroupement
     * @param <K> type de la clé
     * @return Map contenant les groupes de livres
     */
    public <K> Map<K, List<Book>> groupBy(Function<Book, K> fx) {
        return books.stream()
                .collect(Collectors.groupingBy(fx));
    }
}