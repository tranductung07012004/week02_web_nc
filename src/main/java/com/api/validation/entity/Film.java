package com.api.validation.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "film")
public class Film {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "film_id")
    private Integer filmId;
    
    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title must not exceed 255 characters")
    @Column(name = "title", nullable = false, length = 255)
    private String title;
    
    @Size(max = 1000, message = "Description must not exceed 1000 characters")
    @Column(name = "description", length = 1000)
    private String description;
    
    @Min(value = 1900, message = "Release year must be at least 1900")
    @Max(value = 2100, message = "Release year must not exceed 2100")
    @Column(name = "release_year")
    private Integer releaseYear;
    
    @NotNull(message = "Language is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "language_id", nullable = false)
    private Language language;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "original_language_id")
    private Language originalLanguage;
    
    @Min(value = 1, message = "Rental duration must be at least 1 day")
    @Max(value = 365, message = "Rental duration must not exceed 365 days")
    @Column(name = "rental_duration", nullable = false)
    private Integer rentalDuration = 3;
    
    @DecimalMin(value = "0.0", message = "Rental rate must be non-negative")
    @DecimalMax(value = "999.99", message = "Rental rate must not exceed 999.99")
    @Digits(integer = 3, fraction = 2, message = "Rental rate must have at most 3 integer digits and 2 decimal places")
    @Column(name = "rental_rate", nullable = false, precision = 4, scale = 2)
    private BigDecimal rentalRate = BigDecimal.valueOf(4.99);
    
    @Min(value = 1, message = "Length must be at least 1 minute")
    @Max(value = 9999, message = "Length must not exceed 9999 minutes")
    @Column(name = "length")
    private Integer length;
    
    @DecimalMin(value = "0.0", message = "Replacement cost must be non-negative")
    @DecimalMax(value = "999.99", message = "Replacement cost must not exceed 999.99")
    @Digits(integer = 3, fraction = 2, message = "Replacement cost must have at most 3 integer digits and 2 decimal places")
    @Column(name = "replacement_cost", nullable = false, precision = 5, scale = 2)
    private BigDecimal replacementCost = BigDecimal.valueOf(19.99);
    
    @Pattern(regexp = "^(G|PG|PG-13|R|NC-17)$", message = "Rating must be one of: G, PG, PG-13, R, NC-17")
    @Column(name = "rating", length = 5)
    private String rating;
    
    @Size(max = 255, message = "Special features must not exceed 255 characters")
    @Column(name = "special_features", length = 255)
    private String specialFeatures;
    
    @Column(name = "last_update", nullable = false)
    private LocalDateTime lastUpdate;
    
    // Constructors
    public Film() {
        this.lastUpdate = LocalDateTime.now();
    }
    
    public Film(String title, Language language) {
        this();
        this.title = title;
        this.language = language;
    }
    
    // Getters and Setters
    public Integer getFilmId() {
        return filmId;
    }
    
    public void setFilmId(Integer filmId) {
        this.filmId = filmId;
    }
    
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
    
    public Language getLanguage() {
        return language;
    }
    
    public void setLanguage(Language language) {
        this.language = language;
    }
    
    public Language getOriginalLanguage() {
        return originalLanguage;
    }
    
    public void setOriginalLanguage(Language originalLanguage) {
        this.originalLanguage = originalLanguage;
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
    
    public LocalDateTime getLastUpdate() {
        return lastUpdate;
    }
    
    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }
}
