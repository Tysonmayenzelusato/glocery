package com.glocery.service;

import org.springframework.stereotype.Service;

import com.glocery.model.Suggestion;
import com.glocery.model.User;
import com.glocery.repository.SuggestionRepository;

import java.util.List;

@Service
public class SuggestionService {

    private final SuggestionRepository suggestionRepository;

    public SuggestionService(SuggestionRepository suggestionRepository) {
        this.suggestionRepository = suggestionRepository;
    }

    public Suggestion save(Suggestion suggestion) {
        return suggestionRepository.save(suggestion);
    }

    public List<Suggestion> getUserSuggestions(User user) {
        return suggestionRepository.findByUser(user);
    }

    public List<Suggestion> getAll() {
        return suggestionRepository.findAll();
    }
}