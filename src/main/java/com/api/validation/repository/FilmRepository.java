package com.api.validation.repository;

import com.api.validation.entity.Film;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface FilmRepository extends JpaRepository<Film, Integer> {
    
    List<Film> findByTitleContainingIgnoreCase(String title);
    
    List<Film> findByRating(String rating);
    
    List<Film> findByLanguageLanguageId(Integer languageId);
    
    List<Film> findByReleaseYear(Integer releaseYear);
    
    List<Film> findByRentalRateBetween(BigDecimal minRate, BigDecimal maxRate);
    
    List<Film> findByLengthBetween(Integer minLength, Integer maxLength);
    
    List<Film> findByReplacementCostBetween(BigDecimal minCost, BigDecimal maxCost);
    
    @Query("SELECT f FROM Film f WHERE " +
           "(:title IS NULL OR LOWER(f.title) LIKE LOWER(CONCAT('%', :title, '%'))) AND " +
           "(:rating IS NULL OR f.rating = :rating) AND " +
           "(:languageId IS NULL OR f.language.languageId = :languageId) AND " +
           "(:minRate IS NULL OR f.rentalRate >= :minRate) AND " +
           "(:maxRate IS NULL OR f.rentalRate <= :maxRate)")
    Page<Film> findFilmsWithFilters(
        @Param("title") String title,
        @Param("rating") String rating,
        @Param("languageId") Integer languageId,
        @Param("minRate") BigDecimal minRate,
        @Param("maxRate") BigDecimal maxRate,
        Pageable pageable
    );
    
    @Query("SELECT f FROM Film f WHERE f.specialFeatures LIKE %:feature%")
    List<Film> findBySpecialFeature(@Param("feature") String feature);
    
    @Query("SELECT f.rating, COUNT(f) FROM Film f GROUP BY f.rating")
    List<Object[]> countFilmsByRating();
    
    @Query("SELECT f FROM Film f ORDER BY f.replacementCost DESC")
    Page<Film> findMostExpensiveFilms(Pageable pageable);
    
    @Query("SELECT f FROM Film f WHERE f.length IS NOT NULL ORDER BY f.length DESC")
    Page<Film> findLongestFilms(Pageable pageable);
}
