# HTTP Client

A lightweight HTTP client written in Java between
February and April 2026 as an object-oriented programming exercise.

## Features

- HTTP GET requests using HttpURLConnection.
- Configurable base URL and User-Agent.
- Fluent builder pattern.
- Pre-request middleware.
- Response DTO containing the status code and response body.
- Basic response and exception handling.

## Technologies

- Java
- Gradle
- Java standard library

## Project structure

- `HttpClient` - HTTP request execution.
- `HttpClientBuilder` - Client configuration and construction.
- `Middleware` - Pre-request middleware interface.
- `ResponseDto` - HTTP response representation.
- `Main` - Example usage.

## Building

    ./gradlew build

The Main class demonstrates how to configure and use the client.

## Archive status

Educational prototype preserved in its original development state.
Not intended as a production-ready HTTP library.
