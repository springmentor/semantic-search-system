package com.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SearchController {

    private final SemanticSearchService service;

    public SearchController(
            SemanticSearchService service) {
        this.service = service;
    }

    @GetMapping("/search")
    public SearchResponse search(
            @RequestParam String query)
            throws Exception {

        return service.search(query);
    }
}