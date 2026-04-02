package io.github.bajzik;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class HttpClient {

    private final String baseUrl;
    private String userAgent;

    private final List<Middleware> middleware;

    public HttpClient(String baseUrl) {
        this.baseUrl = baseUrl;
        this.middleware = new ArrayList<>();
        this.userAgent = "Mozilla/5.0";
    }

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }

    public void addMiddleware(Middleware m) {
        this.middleware.add(m);
    }

    public void removeMiddleware(int i) {
        this.middleware.remove(i);
    }

    public ResponseDto send(String endpoint) {
        for (Middleware m : this.middleware) {
            m.doBefore(endpoint);
        }
        try {
            URL obj = new URL(baseUrl + endpoint);
            HttpURLConnection con = (HttpURLConnection) obj.openConnection();
            con.setRequestMethod("GET");
            con.setRequestProperty("User-Agent", userAgent);
            int responseCode = con.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) { // success
                BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
                String inputLine;
                StringBuffer response = new StringBuffer();

                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
                in.close();

                return new ResponseDto(responseCode, response.toString());
            } else {
                throw new RuntimeException("Wrong response code: " + responseCode);
            }
        } catch (Exception e) {
            throw new RuntimeException("Request failed", e);
        }
    }
}
