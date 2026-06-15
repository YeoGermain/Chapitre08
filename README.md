# BookShelf

## Description

BookShelf est une application Java permettant de gérer une collection de livres.

Le projet met en œuvre plusieurs concepts fondamentaux de Java :

* Collections (`List`, `Map`)
* Génériques
* Interfaces fonctionnelles
* Expressions Lambda
* Streams API
* Tests unitaires avec JUnit 5
* Assertions avec AssertJ

L'application permet :

* d'ajouter un ou plusieurs livres à une bibliothèque ;
* de consulter les livres enregistrés ;
* de trier les livres selon différents critères ;
* de regrouper les livres selon l'année de publication ;
* de regrouper les livres selon un critère fourni par l'utilisateur.

---

## Structure du projet

```
src
└── bookstoread
    ├── Book.java
    ├── BookShelf.java
    └── BookShelfSpec.java
```

### Book

Représente un livre.

Attributs :

* `title` : titre du livre
* `author` : auteur du livre
* `publishedOn` : date de publication

La classe implémente `Comparable<Book>` afin de permettre le tri naturel des livres par titre.

### BookShelf

Représente une bibliothèque contenant plusieurs livres.

Fonctionnalités :

* ajout de livres ;
* consultation de la collection ;
* tri des livres ;
* regroupement des livres.

### BookShelfSpec

Contient l'ensemble des tests unitaires du projet.

Les tests vérifient :

* l'ajout des livres ;
* l'immuabilité de la collection retournée ;
* le tri des livres ;
* le regroupement des livres.

---

## Fonctionnalités

### Ajouter des livres

```java
BookShelf shelf = new BookShelf();

shelf.add(
    new Book(
        "Effective Java",
        "Joshua Bloch",
        LocalDate.of(2008, 5, 8)
    ),
    new Book(
        "Clean Code",
        "Robert C. Martin",
        LocalDate.of(2008, 8, 1)
    )
);
```

### Consulter les livres

```java
List<Book> books = shelf.books();
```

### Trier les livres par titre

```java
List<Book> sortedBooks = shelf.arrange();
```

### Trier selon un critère personnalisé

```java
List<Book> sortedBooks =
        shelf.arrange(
            Comparator.<Book>naturalOrder().reversed()
        );
```

### Regrouper les livres par année de publication

```java
Map<Year, List<Book>> booksByYear =
        shelf.groupByPublicationYear();
```

### Regrouper les livres par auteur

```java
Map<String, List<Book>> booksByAuthor =
        shelf.groupBy(Book::getAuthor);
```

---

## Exemple de sortie

### Tri alphabétique

Avant :

```
Effective Java
Code Complete
The Mythical Man-Month
```

Après :

```
Code Complete
Effective Java
The Mythical Man-Month
```

---

## Technologies utilisées

* Java 8+
* JUnit 5
* AssertJ
* Maven (optionnel)

---

## Tests

Exécuter les tests avec Maven :

```bash
mvn test
```

Ou directement depuis votre IDE :

* IntelliJ IDEA
* Eclipse
* NetBeans

---

## Concepts Java illustrés

Le projet démontre l'utilisation de :

* l'encapsulation ;
* les collections Java ;
* les Streams ;
* les Lambdas ;
* les références de méthodes ;
* les génériques ;
* les comparateurs ;
* les tests unitaires ;
* la programmation fonctionnelle.

---

## Auteur

Yeo Germain
