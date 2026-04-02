package io.github.bajzik;

public class HttpClientBuilder {

    private String baseUrl;
    private String userAgent;

    public HttpClientBuilder() {
        this.baseUrl = null;
        this.userAgent = null;
    }

    public HttpClientBuilder baseUrl(String baseUrl) {
        this.baseUrl = baseUrl;

        return this;
    }

    public HttpClientBuilder userAgent(String userAgent) {
        this.userAgent = userAgent;

        return this;
    }

    public HttpClient build() {
        validateBaseUrl(baseUrl);

        HttpClient client = new HttpClient(baseUrl);;
        if (userAgent != null) {
            client.setUserAgent(userAgent);
        }

        return client;
    }

    private static void validateBaseUrl(String baseUrl) {
        if (baseUrl == null) {
            throw new NullPointerException("baseUrl cannot be null");
        }

        if (!baseUrl.startsWith("http://") && !baseUrl.startsWith("https://")) {
            throw new IllegalArgumentException("baseUrl must start with http(s)://");
        }
    }
}
