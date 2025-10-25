package com.api.validation.service;

import com.api.validation.dto.*;
import com.api.validation.entity.Film;
import com.api.validation.entity.Language;
import com.api.validation.repository.FilmRepository;
import com.api.validation.repository.LanguageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class FilmService {
    
    @Autowired
    private FilmRepository filmRepository;
    
    @Autowired
    private LanguageRepository languageRepository;
    
    public Page<FilmResponseDTO> getAllFilms(int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
            Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<Film> films = filmRepository.findAll(pageable);
        return films.map(this::convertToResponseDTO);
    }
    
    public FilmResponseDTO getFilmById(Integer id) {
        Optional<Film> film = filmRepository.findById(id);
        return film.map(this::convertToResponseDTO).orElse(null);
    }
    
    public FilmResponseDTO createFilm(FilmRequestDTO requestDTO) {
        Film film = convertToEntity(requestDTO);
        film.setLastUpdate(java.time.LocalDateTime.now());
        Film savedFilm = filmRepository.save(film);
        return convertToResponseDTO(savedFilm);
    }
    
    public FilmResponseDTO updateFilm(Integer id, FilmRequestDTO requestDTO) {
        Optional<Film> existingFilm = filmRepository.findById(id);
        if (existingFilm.isPresent()) {
            Film film = existingFilm.get();
            updateFilmFromDTO(film, requestDTO);
            film.setLastUpdate(java.time.LocalDateTime.now());
            Film savedFilm = filmRepository.save(film);
            return convertToResponseDTO(savedFilm);
        }
        return null;
    }
    
    public boolean deleteFilm(Integer id) {
        if (filmRepository.existsById(id)) {
            filmRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    public Page<FilmResponseDTO> searchFilms(FilmSearchDTO searchDTO, int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
            Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<Film> films = filmRepository.findFilmsWithFilters(
            searchDTO.getTitle(),
            searchDTO.getRating(),
            searchDTO.getLanguageId(),
            searchDTO.getMinRentalRate(),
            searchDTO.getMaxRentalRate(),
            pageable
        );
        
        return films.map(this::convertToResponseDTO);
    }
    
    public List<FilmResponseDTO> findFilmsByTitle(String title) {
        List<Film> films = filmRepository.findByTitleContainingIgnoreCase(title);
        return films.stream().map(this::convertToResponseDTO).collect(Collectors.toList());
    }
    
    public List<FilmResponseDTO> findFilmsByRating(String rating) {
        List<Film> films = filmRepository.findByRating(rating);
        return films.stream().map(this::convertToResponseDTO).collect(Collectors.toList());
    }
    
    public List<FilmResponseDTO> findFilmsByLanguage(Integer languageId) {
        List<Film> films = filmRepository.findByLanguageLanguageId(languageId);
        return films.stream().map(this::convertToResponseDTO).collect(Collectors.toList());
    }
    
    public List<FilmResponseDTO> findFilmsByReleaseYear(Integer releaseYear) {
        List<Film> films = filmRepository.findByReleaseYear(releaseYear);
        return films.stream().map(this::convertToResponseDTO).collect(Collectors.toList());
    }
    
    public List<FilmResponseDTO> findFilmsByRentalRateRange(BigDecimal minRate, BigDecimal maxRate) {
        List<Film> films = filmRepository.findByRentalRateBetween(minRate, maxRate);
        return films.stream().map(this::convertToResponseDTO).collect(Collectors.toList());
    }
    
    public List<FilmResponseDTO> findFilmsByLengthRange(Integer minLength, Integer maxLength) {
        List<Film> films = filmRepository.findByLengthBetween(minLength, maxLength);
        return films.stream().map(this::convertToResponseDTO).collect(Collectors.toList());
    }
    
    public List<FilmResponseDTO> findFilmsByReplacementCostRange(BigDecimal minCost, BigDecimal maxCost) {
        List<Film> films = filmRepository.findByReplacementCostBetween(minCost, maxCost);
        return films.stream().map(this::convertToResponseDTO).collect(Collectors.toList());
    }
    
    public List<FilmResponseDTO> findFilmsBySpecialFeature(String feature) {
        List<Film> films = filmRepository.findBySpecialFeature(feature);
        return films.stream().map(this::convertToResponseDTO).collect(Collectors.toList());
    }
    
    public List<Object[]> getFilmStatisticsByRating() {
        return filmRepository.countFilmsByRating();
    }
    
    public Page<FilmResponseDTO> getMostExpensiveFilms(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Film> films = filmRepository.findMostExpensiveFilms(pageable);
        return films.map(this::convertToResponseDTO);
    }
    
    public Page<FilmResponseDTO> getLongestFilms(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Film> films = filmRepository.findLongestFilms(pageable);
        return films.map(this::convertToResponseDTO);
    }
    
    private FilmResponseDTO convertToResponseDTO(Film film) {
        FilmResponseDTO dto = new FilmResponseDTO();
        dto.setFilmId(film.getFilmId());
        dto.setTitle(film.getTitle());
        dto.setDescription(film.getDescription());
        dto.setReleaseYear(film.getReleaseYear());
        dto.setLanguageId(film.getLanguage() != null ? film.getLanguage().getLanguageId() : null);
        dto.setLanguageName(film.getLanguage() != null ? film.getLanguage().getName() : null);
        dto.setOriginalLanguageId(film.getOriginalLanguage() != null ? film.getOriginalLanguage().getLanguageId() : null);
        dto.setOriginalLanguageName(film.getOriginalLanguage() != null ? film.getOriginalLanguage().getName() : null);
        dto.setRentalDuration(film.getRentalDuration());
        dto.setRentalRate(film.getRentalRate());
        dto.setLength(film.getLength());
        dto.setReplacementCost(film.getReplacementCost());
        dto.setRating(film.getRating());
        dto.setSpecialFeatures(film.getSpecialFeatures());
        dto.setLastUpdate(film.getLastUpdate());
        return dto;
    }
    
    private Film convertToEntity(FilmRequestDTO requestDTO) {
        Film film = new Film();
        film.setTitle(requestDTO.getTitle());
        film.setDescription(requestDTO.getDescription());
        film.setReleaseYear(requestDTO.getReleaseYear());
        
        if (requestDTO.getLanguageId() != null) {
            Optional<Language> language = languageRepository.findById(requestDTO.getLanguageId());
            language.ifPresent(film::setLanguage);
        }
        
        if (requestDTO.getOriginalLanguageId() != null) {
            Optional<Language> originalLanguage = languageRepository.findById(requestDTO.getOriginalLanguageId());
            originalLanguage.ifPresent(film::setOriginalLanguage);
        }
        
        film.setRentalDuration(requestDTO.getRentalDuration());
        film.setRentalRate(requestDTO.getRentalRate());
        film.setLength(requestDTO.getLength());
        film.setReplacementCost(requestDTO.getReplacementCost());
        film.setRating(requestDTO.getRating());
        film.setSpecialFeatures(requestDTO.getSpecialFeatures());
        return film;
    }
    
    private void updateFilmFromDTO(Film film, FilmRequestDTO requestDTO) {
        if (requestDTO.getTitle() != null) {
            film.setTitle(requestDTO.getTitle());
        }
        if (requestDTO.getDescription() != null) {
            film.setDescription(requestDTO.getDescription());
        }
        if (requestDTO.getReleaseYear() != null) {
            film.setReleaseYear(requestDTO.getReleaseYear());
        }
        if (requestDTO.getLanguageId() != null) {
            Optional<Language> language = languageRepository.findById(requestDTO.getLanguageId());
            language.ifPresent(film::setLanguage);
        }
        if (requestDTO.getOriginalLanguageId() != null) {
            Optional<Language> originalLanguage = languageRepository.findById(requestDTO.getOriginalLanguageId());
            originalLanguage.ifPresent(film::setOriginalLanguage);
        }
        if (requestDTO.getRentalDuration() != null) {
            film.setRentalDuration(requestDTO.getRentalDuration());
        }
        if (requestDTO.getRentalRate() != null) {
            film.setRentalRate(requestDTO.getRentalRate());
        }
        if (requestDTO.getLength() != null) {
            film.setLength(requestDTO.getLength());
        }
        if (requestDTO.getReplacementCost() != null) {
            film.setReplacementCost(requestDTO.getReplacementCost());
        }
        if (requestDTO.getRating() != null) {
            film.setRating(requestDTO.getRating());
        }
        if (requestDTO.getSpecialFeatures() != null) {
            film.setSpecialFeatures(requestDTO.getSpecialFeatures());
        }
    }
}
