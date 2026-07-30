package com.example;

import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class SemanticSearchService {

    private final EmbeddingService embeddingService;

    public SemanticSearchService(
            EmbeddingService embeddingService) {
        this.embeddingService = embeddingService;
    }

    public SearchResponse search(String query)
            throws Exception {

        String[] documents = {
                "Steps to change account credentials",
                "How to track your online order",
                "Guide to cancel a product purchase",
                "Instructions for updating payment details",
                "How to contact customer support"
        };

        Map<String, double[]> documentEmbeddings =
                new LinkedHashMap<>();

        for (String doc : documents) {

            documentEmbeddings.put(
                    doc,
                    embeddingService.generateEmbedding(doc)
            );
        }

        double[] queryEmbedding =
                embeddingService.generateEmbedding(query);

        String mostRelevantDocument = null;

        double highestSimilarity = -1;

        for (Map.Entry<String, double[]> entry :
                documentEmbeddings.entrySet()) {

            double similarity =
                    CosineSimilarity.calculate(
                            queryEmbedding,
                            entry.getValue());

            if (similarity > highestSimilarity) {
                highestSimilarity = similarity;
                mostRelevantDocument = entry.getKey();
            }
        }

        return new SearchResponse(
                query,
                mostRelevantDocument,
                highestSimilarity
        );
    }
}