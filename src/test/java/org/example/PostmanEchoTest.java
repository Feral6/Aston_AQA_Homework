package org.example;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PostmanEchoTest {

    private static final String BASE_URL = "https://postman-echo.com";
    private static final String TEXT = "This is expected to be sent back as part of response body.";

    @Test
    void getRequest() {
        Response response = given()
                .baseUri(BASE_URL)
                .queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")
                .when()
                .get("/get");

        Map<String, Object> headers = response.jsonPath().getMap("headers");

        assertEquals(200, response.statusCode());
        assertEquals(Map.of("foo1", "bar1", "foo2", "bar2"), response.jsonPath().getMap("args"));
        assertEquals("https://postman-echo.com/get?foo1=bar1&foo2=bar2", response.jsonPath().getString("url"));
        assertEquals("postman-echo.com", headers.get("host"));
    }

    @Test
    void postRawText() {
        Response response = given()
                .baseUri(BASE_URL)
                .contentType("text/plain")
                .body(TEXT)
                .when()
                .post("/post");

        checkRawTextResponse(response, "/post");
    }

    @Test
    void postFormData() {
        Response response = given()
                .baseUri(BASE_URL)
                .contentType("application/x-www-form-urlencoded; charset=UTF-8")
                .formParam("foo1", "bar1")
                .formParam("foo2", "bar2")
                .when()
                .post("/post");

        Map<String, Object> headers = response.jsonPath().getMap("headers");

        assertEquals(200, response.statusCode());
        assertEquals(Map.of(), response.jsonPath().getMap("args"));
        assertEquals("", response.jsonPath().getString("data"));
        assertEquals(Map.of(), response.jsonPath().getMap("files"));
        assertEquals(Map.of("foo1", "bar1", "foo2", "bar2"), response.jsonPath().getMap("form"));
        assertEquals(Map.of("foo1", "bar1", "foo2", "bar2"), response.jsonPath().getMap("json"));
        assertEquals("https://postman-echo.com/post", response.jsonPath().getString("url"));
        assertEquals("postman-echo.com", headers.get("host"));
        assertTrue(headers.get("content-type").toString().startsWith("application/x-www-form-urlencoded"));
        assertEquals("19", headers.get("content-length"));
    }

    @Test
    void putRequest() {
        Response response = given()
                .baseUri(BASE_URL)
                .contentType("text/plain")
                .body(TEXT)
                .when()
                .put("/put");

        checkRawTextResponse(response, "/put");
    }

    @Test
    void patchRequest() {
        Response response = given()
                .baseUri(BASE_URL)
                .contentType("text/plain")
                .body(TEXT)
                .when()
                .patch("/patch");

        checkRawTextResponse(response, "/patch");
    }

    @Test
    void deleteRequest() {
        Response response = given()
                .baseUri(BASE_URL)
                .contentType("text/plain")
                .body(TEXT)
                .when()
                .delete("/delete");

        checkRawTextResponse(response, "/delete");
    }

    private void checkRawTextResponse(Response response, String path) {
        Map<String, Object> headers = response.jsonPath().getMap("headers");

        assertEquals(200, response.statusCode());
        assertEquals(Map.of(), response.jsonPath().getMap("args"));
        assertEquals(TEXT, response.jsonPath().getString("data"));
        assertEquals(Map.of(), response.jsonPath().getMap("files"));
        assertEquals(Map.of(), response.jsonPath().getMap("form"));
        assertNull(response.jsonPath().get("json"));
        assertEquals(BASE_URL + path, response.jsonPath().getString("url"));
        assertEquals("postman-echo.com", headers.get("host"));
        assertTrue(headers.get("content-type").toString().startsWith("text/plain"));
        assertEquals("58", headers.get("content-length"));
    }
}