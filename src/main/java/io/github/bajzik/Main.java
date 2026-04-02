package io.github.bajzik;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class Main {

    public static void main(String[] args) {
        HttpClient client = new HttpClientBuilder()
                .baseUrl("https://google.com")
                .userAgent("My-Company/Custom-Agent")
                .build();

        client.addMiddleware(new Middleware() {
            @Override
            public void doBefore(String endpoint) {
                System.out.println(endpoint);
            }
        });
        client.addMiddleware(new Middleware() {
            @Override
            public void doBefore(String endpoint) {
                System.out.println(endpoint);
            }
        });
        ResponseDto dto1 = client.send("/");
        System.out.println(dto1.getBody());
        ResponseDto dto2 = client.send("/");
        System.out.println(dto2.getBody());
    }
}