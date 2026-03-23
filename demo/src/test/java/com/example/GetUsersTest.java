package com.example;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetUsersTest extends BaseTest {

    @Test(groups = {"smoke", "regression"})
    public void getDefaultUser() {
        given()
            .header("User-Agent", "Mozilla/5.0")
            .accept("application/json")
        .when()
            .get("/health")
        .then()
            .statusCode(200)
            .contentType("application/json")
            .body("message", equalTo("Hello World!"));
    }

    @Test(groups = {"regression"})
    public void getUserWithName() {
        given()
            .queryParam("name", "Aditi")
            .queryParam("age", 22)
            .header("User-Agent", "Mozilla/5.0")
        .when()
            .get("/info")
        .then()
            .statusCode(200)
            .body("name",equalTo("Aditi"))
            .body("age", equalTo("22"));
    }

    @Test(groups = {"regression"})
    public void validateResponseTime() {
        given()
        .when()
            .get("/")
        .then()
            .time(lessThan(2000L));
    }
}