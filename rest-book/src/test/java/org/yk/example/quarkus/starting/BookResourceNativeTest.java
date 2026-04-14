package org.yk.example.quarkus.starting;

import io.quarkus.test.junit.QuarkusIntegrationTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static jakarta.ws.rs.core.HttpHeaders.ACCEPT;
import static jakarta.ws.rs.core.MediaType.APPLICATION_JSON;
import static org.hamcrest.CoreMatchers.is;

@QuarkusIntegrationTest
public class BookResourceNativeTest extends BookResourceTest {


    @Test
    public void tesGetABookById() {
        given().header(ACCEPT,APPLICATION_JSON)
                .pathParam("id",1)
                .when().get("/api/books/{id}")
                .then()
                .statusCode(200)
                .body("title",is("Understanding Quarkus"))
                .body("author",is("Antonio"))
                .body("yearOfPublication",is(2020))
                .body("genre",is("Information Technology"));
    }
}
