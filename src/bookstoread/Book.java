package bookstoread;

import java.time.LocalDate;

/**
 * Représente un livre.
 * Chaque livre possède :
 * - un titre
 * - un auteur
 * - une date de publication
 *
 * La classe implémente Comparable afin de pouvoir
 * comparer deux livres selon leur titre.
 */
public class Book implements Comparable<Book> {

    // Titre du livre
    private final String title;

    // Auteur du livre
    private final String author;

    // Date de publication du livre
    private final LocalDate publishedOn;

    /**
     * Constructeur permettant d'initialiser un livre.
     *
     * @param title titre du livre
     * @param author auteur du livre
     * @param publishedOn date de publication
     */
    public Book(String title, String author, LocalDate publishedOn) {
        this.title = title;
        this.author = author;
        this.publishedOn = publishedOn;
    }

    /**
     * Retourne le titre du livre.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Retourne l'auteur du livre.
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Retourne la date de publication du livre.
     */
    public LocalDate getPublishedOn() {
        return publishedOn;
    }

    /**
     * Représentation textuelle d'un livre.
     */
    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", publishedOn=" + publishedOn +
                '}';
    }

    /**
     * Compare deux livres selon leur titre.
     * Utilisé pour le tri naturel (ordre alphabétique).
     *
     * @param that livre à comparer
     * @return valeur négative, nulle ou positive
     */
    @Override
    public int compareTo(Book that) {
        return this.title.compareTo(that.title);
    }
}