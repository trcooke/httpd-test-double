package com.trcooke.driver;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.fail;

public class HttpClientProtocolDriver {
    HttpResponse<String> response;
    public void makeRequest(String relativePath) {
        try (HttpClient client = HttpClient.newBuilder()
                .build()) {
            response = client.send(
                    HttpRequest.newBuilder()
                            .uri(URI.create("http://localhost:8000" + relativePath))
                            .build(),
                    HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e) {
            fail();
        }
    }

    public void confirmResponseIs(int expectedResponseStatusCode) {
        if (response.statusCode() == expectedResponseStatusCode) {
            return;
        }
        fail();
    }
}
