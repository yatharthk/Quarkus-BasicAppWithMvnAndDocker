package org.yk.example.quarkus.starting;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static jakarta.ws.rs.core.HttpHeaders.ACCEPT;
import static jakarta.ws.rs.core.MediaType.APPLICATION_JSON;
import static jakarta.ws.rs.core.MediaType.TEXT_PLAIN;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
public class BookResourceTest {

    @Test
    public void tesGetAllBooks() {
        given().header(ACCEPT,APPLICATION_JSON)
                .when().get("/api/books")
                .then()
                .statusCode(200)
                .body("size()",is(5));
    }

    @Test
    public void testCountBooks() {
        given().header(ACCEPT,TEXT_PLAIN)
                .when().get("/api/books/count")
                .then()
                .statusCode(200)
                .body(is("5"));
    }

    @Test
    public void tesGetABookById() {
        given().header(ACCEPT,APPLICATION_JSON)
                .pathParam("id",1)
                .when().get("/api/books/{id}")
                .then()
                .statusCode(200)
                .body("title",is("Understanding Quarkus"))
                .body("author",is("Antonio"))
                .body("yearOfPublication",is(2020));
    }
}
