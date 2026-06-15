package bookstoread;

import static java.util.Arrays.asList;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.Month;
import java.time.Year;
import java.util.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Classe de tests unitaires de BookShelf.
 *
 * Chaque méthode vérifie un comportement précis
 * de la bibliothèque.
 */
public class BookShelfSpec {

    // Bibliothèque utilisée dans les tests
    private BookShelf shelf;

    // Livres de référence pour les tests
    private final Book effectiveJava = new Book(
            "Effective Java",
            "Joshua Bloch",
            LocalDate.of(2008, Month.MAY, 8));

    private final Book codeComplete = new Book(
            "Code Complete",
            "Steve McConnel",
            LocalDate.of(2004, Month.JUNE, 9));

    private final Book mythicalManMonth = new Book(
            "The Mythical Man-Month",
            "Frederick Phillips Brooks",
            LocalDate.of(1975, Month.JANUARY, 1));

    private final Book cleanCode = new Book(
            "Clean Code",
            "Robert C. Martin",
            LocalDate.of(2008, Month.AUGUST, 1));

    /**
     * Exécutée avant chaque test.
     * Initialise une nouvelle bibliothèque vide.
     */
    @BeforeEach
    void init() {
        shelf = new BookShelf();
    }

    /**
     * Vérifie qu'une bibliothèque nouvellement créée est vide.
     */
    @Test
    public void shelfEmptyWhenNoBookAdded() {
        List<Book> books = shelf.books();
        assertTrue(books.isEmpty());
    }

    /**
     * Vérifie que deux livres ajoutés sont bien présents.
     */
    @Test
    void bookshelfContainsTwoBooksWhenTwoBooksAdded() {
        shelf.add(effectiveJava, codeComplete);

        List<Book> books = shelf.books();

        assertEquals(2, books.size());
    }

    /**
     * Vérifie que la bibliothèque reste vide
     * lorsqu'aucun livre n'est ajouté.
     */
    @Test
    public void emptyBookShelfWhenAddIsCalledWithoutBooks() {
        List<Book> books = shelf.books();
        assertTrue(books.isEmpty());
    }

    /**
     * Vérifie que la liste retournée est immuable.
     */
    @Test
    void booksReturnedFromBookShelfIsImmutableForClient() {

        shelf.add(effectiveJava, codeComplete);

        List<Book> books = shelf.books();

        try {
            books.add(mythicalManMonth);
            fail();
        } catch (Exception e) {
            assertTrue(e instanceof UnsupportedOperationException);
        }
    }

    /**
     * Vérifie le tri alphabétique des livres par titre.
     */
    @Test
    void bookshelfArrangedByBookTitle() {

        shelf.add(effectiveJava, codeComplete, mythicalManMonth);

        List<Book> books = shelf.arrange();

        assertEquals(
                asList(codeComplete, effectiveJava, mythicalManMonth),
                books);
    }

    /**
     * Vérifie que l'appel à arrange()
     * ne modifie pas la liste originale.
     */
    @Test
    void booksInBookShelfAreInInsertionOrderAfterCallingArrange() {

        shelf.add(effectiveJava, codeComplete, mythicalManMonth);

        shelf.arrange();

        List<Book> books = shelf.books();

        assertEquals(
                asList(effectiveJava, codeComplete, mythicalManMonth),
                books);
    }

    /**
     * Vérifie le tri selon un comparateur personnalisé.
     */
    @Test
    void bookshelfArrangedByUserProvidedCriteria() {

        shelf.add(effectiveJava, codeComplete, mythicalManMonth);

        List<Book> books =
                shelf.arrange(
                        Comparator.<Book>naturalOrder().reversed());

        assertEquals(
                asList(mythicalManMonth, effectiveJava, codeComplete),
                books);
    }

    /**
     * Vérifie le regroupement des livres
     * par année de publication.
     */
    @Test
    @DisplayName("books inside bookshelf are grouped by publication year")
    void groupBooksInsideBookShelfByPublicationYear() {

        shelf.add(effectiveJava, codeComplete,
                mythicalManMonth, cleanCode);

        Map<Year, List<Book>> booksByPublicationYear =
                shelf.groupByPublicationYear();

        assertThat(booksByPublicationYear)
                .containsKey(Year.of(2008))
                .containsValues(Arrays.asList(effectiveJava, cleanCode));
    }

    /**
     * Vérifie le regroupement selon un critère personnalisé.
     * Ici : le nom de l'auteur.
     */
    @Test
    @DisplayName("Les livres sont regroupés par auteur")
    void groupBooksByUserProvidedCriteria() {

        shelf.add(effectiveJava, codeComplete,
                mythicalManMonth, cleanCode);

        Map<String, List<Book>> booksByAuthor =
                shelf.groupBy(Book::getAuthor);

        assertThat(booksByAuthor)
                .containsKey("Joshua Bloch")
                .containsValues(Collections.singletonList(effectiveJava));
    }
}