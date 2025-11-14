package com.viplav.todo;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@QuarkusTest
public class TodoResourceTest {

    @Test
    void testCreateAndList() {
        // Create
        given()
            .contentType(ContentType.JSON)
            .body("{\"title\":\"Learn Quarkus\",\"description\":\"Build a POC\"}")
        .when()
            .post("/api/todos")
        .then()
            .statusCode(201)
            .body("id", notNullValue())
            .body("title", equalTo("Learn Quarkus"));

        // List
        given()
        .when()
            .get("/api/todos")
        .then()
            .statusCode(200)
            .body("$", not(empty()));
    }
}
