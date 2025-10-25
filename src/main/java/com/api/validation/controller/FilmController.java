package com.api.validation.controller;

import com.api.validation.dto.*;
import com.api.validation.service.FilmService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/films")
@Tag(name = "Film Management", description = "APIs for managing films in the Sakila database")
@Validated
public class FilmController {
    
    @Autowired
    private FilmService filmService;
    
    @GetMapping
    @Operation(summary = "Get all films", description = "Retrieve all films with pagination and sorting")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved films",
            content = @Content(schema = @Schema(implementation = ApiResponseDTO.class))),
        @ApiResponse(responseCode = "400", description = "Invalid parameters")
    })
    public ResponseEntity<ApiResponseDTO<Page<FilmResponseDTO>>> getAllFilms(
            @Parameter(description = "Page number (0-based)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Sort field") @RequestParam(defaultValue = "filmId") String sortBy,
            @Parameter(description = "Sort direction (asc/desc)") @RequestParam(defaultValue = "asc") String sortDir) {
        
        Page<FilmResponseDTO> films = filmService.getAllFilms(page, size, sortBy, sortDir);
        return ResponseEntity.ok(ApiResponseDTO.success("Films retrieved successfully", films));
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get film by ID", description = "Retrieve a specific film by its ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Film found"),
        @ApiResponse(responseCode = "404", description = "Film not found")
    })
    public ResponseEntity<ApiResponseDTO<FilmResponseDTO>> getFilmById(
            @Parameter(description = "Film ID") @PathVariable Integer id) {
        
        FilmResponseDTO film = filmService.getFilmById(id);
        if (film != null) {
            return ResponseEntity.ok(ApiResponseDTO.success("Film found", film));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponseDTO.error("Film not found with ID: " + id, HttpStatus.NOT_FOUND.value()));
        }
    }
    
    @PostMapping
    @Operation(summary = "Create new film", description = "Create a new film with validation")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Film created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    public ResponseEntity<ApiResponseDTO<FilmResponseDTO>> createFilm(
            @Valid @RequestBody FilmRequestDTO filmRequestDTO) {
        
        FilmResponseDTO createdFilm = filmService.createFilm(filmRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponseDTO.success("Film created successfully", createdFilm));
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update film", description = "Update an existing film by ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Film updated successfully"),
        @ApiResponse(responseCode = "404", description = "Film not found"),
        @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    public ResponseEntity<ApiResponseDTO<FilmResponseDTO>> updateFilm(
            @Parameter(description = "Film ID") @PathVariable Integer id,
            @Valid @RequestBody FilmRequestDTO filmRequestDTO) {
        
        FilmResponseDTO updatedFilm = filmService.updateFilm(id, filmRequestDTO);
        if (updatedFilm != null) {
            return ResponseEntity.ok(ApiResponseDTO.success("Film updated successfully", updatedFilm));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponseDTO.error("Film not found with ID: " + id, HttpStatus.NOT_FOUND.value()));
        }
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete film", description = "Delete a film by ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Film deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Film not found")
    })
    public ResponseEntity<ApiResponseDTO<String>> deleteFilm(
            @Parameter(description = "Film ID") @PathVariable Integer id) {
        
        boolean deleted = filmService.deleteFilm(id);
        if (deleted) {
            return ResponseEntity.ok(ApiResponseDTO.success("Film deleted successfully", "Film with ID " + id + " has been deleted"));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponseDTO.error("Film not found with ID: " + id, HttpStatus.NOT_FOUND.value()));
        }
    }
    
    @PostMapping("/search")
    @Operation(summary = "Search films", description = "Search films with multiple filters")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Search completed successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid search parameters")
    })
    public ResponseEntity<ApiResponseDTO<Page<FilmResponseDTO>>> searchFilms(
            @Valid @RequestBody FilmSearchDTO searchDTO,
            @Parameter(description = "Page number (0-based)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Sort field") @RequestParam(defaultValue = "filmId") String sortBy,
            @Parameter(description = "Sort direction (asc/desc)") @RequestParam(defaultValue = "asc") String sortDir) {
        
        Page<FilmResponseDTO> films = filmService.searchFilms(searchDTO, page, size, sortBy, sortDir);
        return ResponseEntity.ok(ApiResponseDTO.success("Search completed successfully", films));
    }
    
    @GetMapping("/search/title")
    @Operation(summary = "Find films by title", description = "Search films by title (case-insensitive)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Films found successfully")
    })
    public ResponseEntity<ApiResponseDTO<List<FilmResponseDTO>>> findFilmsByTitle(
            @Parameter(description = "Title search term") @RequestParam String title) {
        
        List<FilmResponseDTO> films = filmService.findFilmsByTitle(title);
        return ResponseEntity.ok(ApiResponseDTO.success("Films found by title", films));
    }
    
    @GetMapping("/search/rating")
    @Operation(summary = "Find films by rating", description = "Search films by rating (G, PG, PG-13, R, NC-17)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Films found successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid rating")
    })
    public ResponseEntity<ApiResponseDTO<List<FilmResponseDTO>>> findFilmsByRating(
            @Parameter(description = "Film rating") @RequestParam String rating) {
        
        List<FilmResponseDTO> films = filmService.findFilmsByRating(rating);
        return ResponseEntity.ok(ApiResponseDTO.success("Films found by rating", films));
    }
    
    @GetMapping("/search/language")
    @Operation(summary = "Find films by language", description = "Search films by language ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Films found successfully")
    })
    public ResponseEntity<ApiResponseDTO<List<FilmResponseDTO>>> findFilmsByLanguage(
            @Parameter(description = "Language ID") @RequestParam Integer languageId) {
        
        List<FilmResponseDTO> films = filmService.findFilmsByLanguage(languageId);
        return ResponseEntity.ok(ApiResponseDTO.success("Films found by language", films));
    }
    
    @GetMapping("/search/year")
    @Operation(summary = "Find films by release year", description = "Search films by release year")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Films found successfully")
    })
    public ResponseEntity<ApiResponseDTO<List<FilmResponseDTO>>> findFilmsByReleaseYear(
            @Parameter(description = "Release year") @RequestParam Integer releaseYear) {
        
        List<FilmResponseDTO> films = filmService.findFilmsByReleaseYear(releaseYear);
        return ResponseEntity.ok(ApiResponseDTO.success("Films found by release year", films));
    }
}
