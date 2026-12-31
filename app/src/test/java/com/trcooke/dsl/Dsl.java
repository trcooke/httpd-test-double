package com.trcooke.dsl;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.io.IOException;

public class Dsl {
    protected HttpServerDsl server = new HttpServerDsl();

    @BeforeEach
    void setup() throws IOException {
        server.start();
    }

    @AfterEach
    void teardown() {
        server.stop();
    }
}
