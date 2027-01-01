package com.trcooke.dsl;

import com.trcooke.HttpServerTestDouble;
import com.trcooke.driver.HttpClientProtocolDriver;
import com.trcooke.driver.HttpServerTestDoubleProtocolDriver;
import org.junit.jupiter.api.BeforeEach;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.fail;

public class Dsl {
    protected HttpClientDsl client;

    @BeforeEach
    void setup() {
        HttpServerTestDouble sut = new HttpServerTestDouble();
        HttpServerDsl server = new HttpServerDsl(new HttpServerTestDoubleProtocolDriver(sut));
        try {
            server.start();
        } catch (IOException e) {
            fail();
        }
        client = new HttpClientDsl(new HttpClientProtocolDriver());
    }
}
