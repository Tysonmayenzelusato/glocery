package com.glocery.controller;

import org.springframework.web.bind.annotation.*;

import com.glocery.model.Suggestion;
import com.glocery.service.SuggestionService;

import java.util.List;

@RestController
@RequestMapping("/api/suggestions")
public class SuggestionController {

    private final SuggestionService suggestionService;

    public SuggestionController(SuggestionService suggestionService) {
        this.suggestionService = suggestionService;
    }

    @PostMapping
    public Suggestion create(@RequestBody Suggestion suggestion) {
        return suggestionService.save(suggestion);
    }

    @GetMapping
    public List<Suggestion> getAll() {
        return suggestionService.getAll();
    }
}