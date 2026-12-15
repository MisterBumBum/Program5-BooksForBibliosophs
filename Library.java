package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

/**
 * @author Josh Fromson
 * @email jafromso@mtu.edu
 * @date 12/14/2026
 */
public class Library {
    private List<Book> books;

    public Library() {
        this.books = new ArrayList<>();
    }

    public Library(List<Book> books) {
        this.books = (books == null) ? new ArrayList<>() : new ArrayList<>(books);
    }

    public void loadBooks(String filename) {
        File file = new File(filename);
        try (Scanner scanner = new Scanner(file)) {
            String countLine = nextNonBlankLine(scanner);
            if (countLine == null) {
                return;
            }
            int count = Integer.parseInt(countLine);

            for (int i = 0; i < count; i++) {
                String idLine = nextNonBlankLine(scanner);
                if (idLine == null) {
                    break;
                }
                int id = Integer.parseInt(idLine);

                String title = nextNonBlankLine(scanner);
                String author = nextNonBlankLine(scanner);
                String keywordsLine = scanner.hasNextLine() ? scanner.nextLine().trim() : "";

                if (title == null || author == null) {
                    break;
                }

                List<String> keywords = new ArrayList<>();
                if (!keywordsLine.isEmpty()) {
                    for (String rawKeyword : keywordsLine.split(",")) {
                        String trimmed = rawKeyword.trim();
                        if (!trimmed.isEmpty()) {
                            keywords.add(trimmed);
                        }
                    }
                }

                books.add(new Book(title, author, id, keywords));
            }
        } catch (FileNotFoundException e) {
            System.err.println("Could not find file: " + filename);
        } catch (NumberFormatException e) {
            System.err.println("Invalid number format in file: " + e.getMessage());
        }
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    public boolean removeBook(Book book) {
        return books.remove(book);
    }

    public Book getBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    public List<String> getAllKeywords() {
        List<String> all = new ArrayList<>();
        for (Book book : books) {
            all.addAll(book.getKeywords());
        }
        return List.copyOf(Set.copyOf(all));
    }

    public List<Book> getAllBooksByAuthor(String author) {
        List<Book> matches = new ArrayList<>();
        if (author == null) {
            return matches;
        }
        for (Book book : books) {
            if (book.getAuthor() != null && book.getAuthor().equalsIgnoreCase(author)) {
                matches.add(book);
            }
        }
        return matches;
    }

    public List<Book> getAllBooksWithKeyword(String keyword) {
        List<Book> matches = new ArrayList<>();
        if (keyword == null) {
            return matches;
        }
        for (Book book : books) {
            for (String kw : book.getKeywords()) {
                if (kw != null && kw.equalsIgnoreCase(keyword)) {
                    matches.add(book);
                    break;
                }
            }
        }
        return matches;
    }

    public List<Book> getAllBooksWithTitleLike(String searchTerm) {
        List<Book> matches = new ArrayList<>();
        if (searchTerm == null) {
            return matches;
        }
        String lowerTerm = searchTerm.toLowerCase();
        for (Book book : books) {
            if (book.getTitle() != null && book.getTitle().toLowerCase().contains(lowerTerm)) {
                matches.add(book);
            }
        }
        return matches;
    }

    private static String nextNonBlankLine(Scanner scanner) {
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
        }
        return null;
    }
}