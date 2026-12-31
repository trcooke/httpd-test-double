package com.trcooke.driver;

import com.trcooke.HttpServerTestDouble;

import java.io.IOException;

public class HttpServerTestDoubleProtocolDriver {
    private final HttpServerTestDouble httpServerTestDouble;

    public HttpServerTestDoubleProtocolDriver(HttpServerTestDouble httpServerTestDouble) {
        this.httpServerTestDouble = httpServerTestDouble;
    }

    public void startHttpServer() throws IOException {
        httpServerTestDouble.start();
    }
}
