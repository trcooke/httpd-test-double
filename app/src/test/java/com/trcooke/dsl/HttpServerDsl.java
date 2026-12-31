package com.trcooke.dsl;

import com.trcooke.HttpServerTestDouble;

import java.io.IOException;

public class HttpServerDsl {
    private HttpServerTestDouble server = new HttpServerTestDouble();
    public void start() throws IOException {
        server.start();
    }

    public void stop() {
        server.stop();
    }
}
