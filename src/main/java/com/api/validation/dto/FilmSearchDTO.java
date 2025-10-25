package com.api.validation.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class FilmSearchDTO {
    
    @Size(max = 255, message = "Title search term must not exceed 255 characters")
    private String title;
    
    @Pattern(regexp = "^(G|PG|PG-13|R|NC-17)$", message = "Rating must be one of: G, PG, PG-13, R, NC-17")
    private String rating;
    
    @Positive(message = "Language ID must be positive")
    private Integer languageId;
    
    @DecimalMin(value = "0.0", message = "Min rental rate must be non-negative")
    @DecimalMax(value = "999.99", message = "Min rental rate must not exceed 999.99")
    private BigDecimal minRentalRate;
    
    @DecimalMin(value = "0.0", message = "Max rental rate must be non-negative")
    @DecimalMax(value = "999.99", message = "Max rental rate must not exceed 999.99")
    private BigDecimal maxRentalRate;

    
    // Constructors
    public FilmSearchDTO() {}
    
    // Getters and Setters
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getRating() {
        return rating;
    }
    
    public void setRating(String rating) {
        this.rating = rating;
    }
    
    public Integer getLanguageId() {
        return languageId;
    }
    
    public void setLanguageId(Integer languageId) {
        this.languageId = languageId;
    }

    public BigDecimal getMinRentalRate() {
        return minRentalRate;
    }

    public BigDecimal getMaxRentalRate() {
        return maxRentalRate;
    }
}
