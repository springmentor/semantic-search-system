package com.example;

public class SearchResponse {

    private String query;
    private String document;
    private double similarityScore;

    public SearchResponse() {
    }

    public SearchResponse(
            String query,
            String document,
            double similarityScore) {

        this.query = query;
        this.document = document;
        this.similarityScore = similarityScore;
    }

    public String getQuery() {
        return query;
    }

    public void setQuery(String query) {
        this.query = query;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public double getSimilarityScore() {
        return similarityScore;
    }

    public void setSimilarityScore(
            double similarityScore) {
        this.similarityScore = similarityScore;
    }
}