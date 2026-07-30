package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SemanticSearchApp {

    public static void main(String[] args) {
        SpringApplication.run(
                SemanticSearchApp.class,
                args
        );
    }
}


// package com.example;

// import java.util.LinkedHashMap;
// import java.util.Map;
// import java.util.Scanner;

// public class SemanticSearchApp {

//     public static void main(String[] args) {

//         Scanner scanner = new Scanner(System.in);

//         try {

//             EmbeddingService embeddingService =
//                     new EmbeddingService();

//             String[] documents = {
//                     "Steps to change account credentials",
//                     "How to track your online order",
//                     "Guide to cancel a product purchase",
//                     "Instructions for updating payment details",
//                     "How to contact customer support"
//             };

//             Map<String, double[]> documentEmbeddings =
//                     new LinkedHashMap<>();

//             System.out.println(
//                     "Generating document embeddings...");

//             for (String document : documents) {

//                 double[] embedding =
//                         embeddingService
//                                 .generateEmbedding(document);

//                 documentEmbeddings.put(
//                         document,
//                         embedding
//                 );
//             }

//             System.out.println(
//                     "Document embeddings generated successfully.");

//             System.out.print("\nEnter your search query: ");

//             String query = scanner.nextLine();

//             double[] queryEmbedding =
//                     embeddingService
//                             .generateEmbedding(query);

//             String mostRelevantDocument = null;

//             double highestSimilarity = -1.0;

//             for (Map.Entry<String, double[]> entry
//                     : documentEmbeddings.entrySet()) {

//                 double similarity =
//                         CosineSimilarity.calculate(
//                                 queryEmbedding,
//                                 entry.getValue()
//                         );

//                 if (similarity > highestSimilarity) {

//                     highestSimilarity = similarity;

//                     mostRelevantDocument =
//                             entry.getKey();
//                 }
//             }

//             System.out.println(
//                     "\nMost Relevant Document:\n");

//             System.out.println(
//                     mostRelevantDocument);

//             System.out.printf(
//                     "\nSimilarity Score: %.2f%n",
//                     highestSimilarity);

//         } catch (Exception e) {

//             System.out.println(
//                     "Error: " + e.getMessage());

//         } finally {

//             scanner.close();
//         }
//     }
// }


