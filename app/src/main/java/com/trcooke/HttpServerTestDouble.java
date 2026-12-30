package com.trcooke;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;

public class HttpServerTestDouble {
    public void start() throws IOException {
        System.out.println("Starting server...");
        HttpServer server = HttpServer.create(new InetSocketAddress(8000), 0);
        server.createContext("/", new MyFirstHandler());

        server.setExecutor(null);
        server.start();
        System.out.println("Server running...");
    }

    public static void main(String[] args) throws IOException {
        new HttpServerTestDouble().start();
    }

    private static class MyFirstHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange httpExchange) throws IOException {
            httpExchange.sendResponseHeaders(404, 0);
            httpExchange.getResponseBody().close();
        }
    }
}
