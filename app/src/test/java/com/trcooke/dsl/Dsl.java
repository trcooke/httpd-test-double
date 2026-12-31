package com.trcooke.dsl;

import com.trcooke.HttpServerTestDouble;
import com.trcooke.driver.HttpClientProtocolDriver;
import com.trcooke.driver.HttpServerTestDoubleProtocolDriver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.io.IOException;

public class Dsl {
    protected HttpClientDsl client;

    @BeforeEach
    void setup() throws IOException {
        HttpServerTestDouble sut = new HttpServerTestDouble();
        HttpServerDsl server = new HttpServerDsl(new HttpServerTestDoubleProtocolDriver(sut));
        server.start();
        client = new HttpClientDsl(new HttpClientProtocolDriver());
    }
}
