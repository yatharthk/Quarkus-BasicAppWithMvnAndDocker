package org.yk.example.quarkus.starting.repo;

import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.yk.example.quarkus.starting.Book;

import java.util.List;

@ApplicationScoped
public class BookRepository {

    @ConfigProperty(name = "books.genre",defaultValue = "Sci-Fi")
    String genre;

    public List<Book> getBooks() {
        return List.of(
                new Book(1, "Understanding Quarkus", "Antonio", 2020, genre),
                new Book(2, "Practicing Quarkus", "Antionio", 2020, genre),
                new Book(3, "Effective Java", "Josh Bloch", 2001, genre),
                new Book(4, "Thinking in Java", "Bruce Eckel", 1998, genre),
                new Book(5, "Thinking in Java 2", "Marcel", 2020, genre));
    }
}
