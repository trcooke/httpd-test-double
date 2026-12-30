package com.trcooke;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

class AcceptanceTests {
    @Test void byDefaultRespondsWith404NotFound() {
        HttpServerTestDouble server = new HttpServerTestDouble();
        try {
            server.start();
        } catch (IOException e) {
            fail();
        }
        try (HttpClient client = HttpClient.newBuilder()
                .build()) {
            HttpResponse<String> response = client.send(
                    HttpRequest.newBuilder()
                            .uri(URI.create("http://localhost:8000/"))
                            .build(),
                    HttpResponse.BodyHandlers.ofString());
            assertEquals(404, response.statusCode());
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
