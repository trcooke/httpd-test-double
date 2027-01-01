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
            fail("Unable to send HTTP request: " + e.getMessage());
        }
    }

    public void confirmResponseIs(int expectedResponseStatusCode) {
        int responseStatusCode = response.statusCode();
        if (responseStatusCode == expectedResponseStatusCode) {
            return;
        }
        fail("Response code expected: " + expectedResponseStatusCode + ", but got: " + responseStatusCode);
    }
}
