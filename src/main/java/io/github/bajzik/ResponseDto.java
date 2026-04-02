package io.github.bajzik;

public class ResponseDto {

    private final int status;
    private final String body;

    public ResponseDto(int status, String body) {
        this.status = status;
        this.body = body;
    }

    public int getStatus() {
        return status;
    }

    public String getBody() {
        return body;
    }
}
