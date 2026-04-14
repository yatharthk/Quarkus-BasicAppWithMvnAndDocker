package org.yk.example.quarkus.starting;


import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.jboss.logging.Logger;
import org.yk.example.quarkus.starting.repo.BookRepository;

import java.util.List;
import java.util.Optional;

@Path("/api/books")
public class BookResource {


    @Inject
    Logger logger;

    @Inject
    BookRepository bookRepository;


    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Book> getBooks() {
        logger.info("Return All Books");
        return bookRepository.getBooks();
    }

    @GET
    @Path("/count")
    @Produces(MediaType.TEXT_PLAIN)
    public long countBooks() {
        logger.info("Return count of all Books");
        return bookRepository.getBooks().size();
    }

    @GET
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Optional<Book> getBook(@PathParam("id") int id) {
        logger.info("Return Single Book with id: " + id);
        return bookRepository.getBooks().stream().filter(book -> book.getId() == id).findFirst();
    }
}
