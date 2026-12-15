package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        library.loadBooks("librarybooks.txt");

        // Change these variables to test different searches
        String keywordQuery = "science fiction";
        String titleQuery = "dune";
        String authorQuery = "Ernest Cline";
        int bookIdQuery = 5;

        List<String> allKeywords = library.getAllKeywords();
        System.out.println("Total books: " + library.getAllBooks().size());
        System.out.println("All unique keywords (" + allKeywords.size() + "): " + allKeywords);

        System.out.println("\n--- Book by ID: " + bookIdQuery + " ---");
        Book byId = library.getBookById(bookIdQuery);
        System.out.println(byId != null ? formatBook(byId) : "Not found");

        System.out.println("\n--- Keyword: \"" + keywordQuery + "\" ---");
        List<Book> byKeyword = library.getAllBooksWithKeyword(keywordQuery);
        printBooks(byKeyword);

        System.out.println("\n--- Title like: \"" + titleQuery + "\" ---");
        List<Book> byTitle = library.getAllBooksWithTitleLike(titleQuery);
        printBooks(byTitle);

        System.out.println("\n--- Author: \"" + authorQuery + "\" ---");
        List<Book> byAuthor = library.getAllBooksByAuthor(authorQuery);
        printBooks(byAuthor);
    }

    private static void printBooks(List<Book> books) {
        System.out.println("Matches: " + books.size());
        for (Book book : books) {
            System.out.println("  " + formatBook(book));
        }
    }

    private static String formatBook(Book book) {
        return "[" + book.getId() + "] " + book.getTitle()
                + " — " + book.getAuthor()
                + " (" + String.join(", ", book.getKeywords()) + ")";
    }
}
