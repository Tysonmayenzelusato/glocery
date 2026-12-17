package com.glocery.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.glocery.model.Suggestion;
import com.glocery.model.User;

import java.util.List;

public interface SuggestionRepository extends JpaRepository<Suggestion, Long> {

    List<Suggestion> findByUser(User user);

}