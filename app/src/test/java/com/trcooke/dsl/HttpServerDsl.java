package com.trcooke.dsl;

import com.trcooke.HttpServerTestDouble;
import com.trcooke.driver.HttpServerTestDoubleProtocolDriver;

import java.io.IOException;

public class HttpServerDsl {
    private final HttpServerTestDoubleProtocolDriver driver;

    public HttpServerDsl(HttpServerTestDoubleProtocolDriver driver) {
        this.driver = driver;
    }

    public void start() throws IOException {
        driver.startHttpServer();
    }
}
