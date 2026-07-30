package com.example;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;
import org.springframework.stereotype.Service;
@Service
public class EmbeddingService {

    private static final String API_KEY =
            System.getenv("OPENAI_API_KEY");
           
    private static final String EMBEDDING_URL =
            "https://api.openai.com/v1/embeddings";

    private final ObjectMapper mapper;
    private final HttpClient client;

    public EmbeddingService() {
        this.mapper = new ObjectMapper();
        this.client = HttpClient.newHttpClient();
    }

    public double[] generateEmbedding(String text) throws Exception {

        if (API_KEY == null || API_KEY.isBlank()) {
            throw new IllegalStateException(
                    "OPENAI_API_KEY environment variable is not set");
        }

        Map<String, Object> requestMap = Map.of(
                "model", "text-embedding-3-small",
                "input", text
        );

        String requestBody =
                mapper.writeValueAsString(requestMap);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(EMBEDDING_URL))
                .header("Authorization", "Bearer " + API_KEY)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() < 200
                || response.statusCode() >= 300) {

            throw new RuntimeException(
                    "Embedding API request failed: "
                            + response.body());
        }

        JsonNode root = mapper.readTree(response.body());

        JsonNode embeddingNode =
                root.path("data")
                        .path(0)
                        .path("embedding");

        if (!embeddingNode.isArray()) {
            throw new RuntimeException(
                    "Embedding not found in AI response");
        }

        double[] embedding =
                new double[embeddingNode.size()];

        for (int i = 0; i < embeddingNode.size(); i++) {
            embedding[i] =
                    embeddingNode.get(i).asDouble();
        }

        return embedding;
    }
}