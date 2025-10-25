package com.api.validation.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class FilmRequestDTO {
    
    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title must not exceed 255 characters")
    private String title;
    
    @Size(max = 1000, message = "Description must not exceed 1000 characters")
    private String description;
    
    @Min(value = 1900, message = "Release year must be at least 1900")
    @Max(value = 2100, message = "Release year must not exceed 2100")
    private Integer releaseYear;
    
    @NotNull(message = "Language ID is required")
    @Positive(message = "Language ID must be positive")
    private Integer languageId;
    
    @Positive(message = "Original language ID must be positive")
    private Integer originalLanguageId;
    
    @Min(value = 1, message = "Rental duration must be at least 1 day")
    @Max(value = 365, message = "Rental duration must not exceed 365 days")
    private Integer rentalDuration = 3;
    
    @DecimalMin(value = "0.0", message = "Rental rate must be non-negative")
    @DecimalMax(value = "999.99", message = "Rental rate must not exceed 999.99")
    @Digits(integer = 3, fraction = 2, message = "Rental rate must have at most 3 integer digits and 2 decimal places")
    private BigDecimal rentalRate = BigDecimal.valueOf(4.99);
    
    @Min(value = 1, message = "Length must be at least 1 minute")
    @Max(value = 9999, message = "Length must not exceed 9999 minutes")
    private Integer length;
    
    @DecimalMin(value = "0.0", message = "Replacement cost must be non-negative")
    @DecimalMax(value = "999.99", message = "Replacement cost must not exceed 999.99")
    @Digits(integer = 3, fraction = 2, message = "Replacement cost must have at most 3 integer digits and 2 decimal places")
    private BigDecimal replacementCost = BigDecimal.valueOf(19.99);
    
    @Pattern(regexp = "^(G|PG|PG-13|R|NC-17)$", message = "Rating must be one of: G, PG, PG-13, R, NC-17")
    private String rating;
    
    @Size(max = 255, message = "Special features must not exceed 255 characters")
    private String specialFeatures;
    
    // Constructors
    public FilmRequestDTO() {}
    
    // Getters and Setters
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Integer getReleaseYear() {
        return releaseYear;
    }
    
    public void setReleaseYear(Integer releaseYear) {
        this.releaseYear = releaseYear;
    }
    
    public Integer getLanguageId() {
        return languageId;
    }
    
    public void setLanguageId(Integer languageId) {
        this.languageId = languageId;
    }
    
    public Integer getOriginalLanguageId() {
        return originalLanguageId;
    }
    
    public void setOriginalLanguageId(Integer originalLanguageId) {
        this.originalLanguageId = originalLanguageId;
    }
    
    public Integer getRentalDuration() {
        return rentalDuration;
    }
    
    public void setRentalDuration(Integer rentalDuration) {
        this.rentalDuration = rentalDuration;
    }
    
    public BigDecimal getRentalRate() {
        return rentalRate;
    }
    
    public void setRentalRate(BigDecimal rentalRate) {
        this.rentalRate = rentalRate;
    }
    
    public Integer getLength() {
        return length;
    }
    
    public void setLength(Integer length) {
        this.length = length;
    }
    
    public BigDecimal getReplacementCost() {
        return replacementCost;
    }
    
    public void setReplacementCost(BigDecimal replacementCost) {
        this.replacementCost = replacementCost;
    }
    
    public String getRating() {
        return rating;
    }
    
    public void setRating(String rating) {
        this.rating = rating;
    }
    
    public String getSpecialFeatures() {
        return specialFeatures;
    }
    
    public void setSpecialFeatures(String specialFeatures) {
        this.specialFeatures = specialFeatures;
    }
}
