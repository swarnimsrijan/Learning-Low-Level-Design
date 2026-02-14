package book;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

// Uses simple in-memory maps: title -> list, authorName -> list, etc.
public class Catalog {

    private Map<String, List<BookItem>> bookTitles = new HashMap<>();
    private Map<String, List<BookItem>> bookAuthors = new HashMap<>();
    private Map<String, List<BookItem>> bookSubjects = new HashMap<>();
    private Map<LocalDate, List<BookItem>> bookPublicationDates = new HashMap<>();

    public void addBookItem(BookItem item) {
        bookTitles.computeIfAbsent(item.getTitle().toLowerCase(), k -> new ArrayList<>()).add(item);

        item.getAuthors().forEach(a ->
                bookAuthors.computeIfAbsent(a.getName().toLowerCase(), k -> new ArrayList<>()).add(item)
        );

        bookSubjects.computeIfAbsent(item.getSubject().toLowerCase(), k -> new ArrayList<>()).add(item);

        // here we assume publication date lives in BookItem
        bookPublicationDates.computeIfAbsent(item.getPublicationDate(), k -> new ArrayList<>()).add(item);
    }

    public List<BookItem> searchByTitle(String title) {
        return bookTitles.getOrDefault(title.toLowerCase(), Collections.emptyList());
    }

    public List<BookItem> searchByAuthor(String author) {
        return bookAuthors.getOrDefault(author.toLowerCase(), Collections.emptyList());
    }

    public List<BookItem> searchBySubject(String subject) {
        return bookSubjects.getOrDefault(subject.toLowerCase(), Collections.emptyList());
    }

    public List<BookItem> searchByPublicationDate(LocalDate date) {
        return bookPublicationDates.getOrDefault(date, Collections.emptyList());
    }

    public List<BookItem> listAll() {
        return bookTitles.values().stream().flatMap(List::stream).distinct().collect(Collectors.toList());
    }
}
