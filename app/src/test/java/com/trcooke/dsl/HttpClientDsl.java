package com.trcooke.dsl;

import com.trcooke.driver.HttpClientProtocolDriver;

public class HttpClientDsl {
    private final HttpClientProtocolDriver httpClientProtocolDriver;

    public HttpClientDsl(HttpClientProtocolDriver httpClientProtocolDriver) {
        this.httpClientProtocolDriver = httpClientProtocolDriver;
    }

    public void makeRequest(String relativePath) {
        httpClientProtocolDriver.makeRequest(relativePath);
    }

    public void confirmResponseIs(int expectedResponseStatusCode) {
        httpClientProtocolDriver.confirmResponseIs(expectedResponseStatusCode);
    }
}
