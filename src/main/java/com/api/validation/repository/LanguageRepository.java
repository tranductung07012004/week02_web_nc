package com.api.validation.repository;

import com.api.validation.entity.Language;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LanguageRepository extends JpaRepository<Language, Integer> {
    
    List<Language> findByNameContainingIgnoreCase(String name);
}
