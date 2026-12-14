package com.portfolio.my_portfolio_backend.rest;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.portfolio.my_portfolio_backend.model.Experience;
import com.portfolio.my_portfolio_backend.service.IExperienceService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/experience")
@RequiredArgsConstructor
public class ExperienceRestController {

    private final IExperienceService experienceService;

    @GetMapping("/all")
    public List<Experience> getAllExperience() {
        return experienceService.findAll();
    }

    @GetMapping("/{id}")
    public Experience getExperienceById(@PathVariable("id") Long id) {
        return experienceService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Experiencia no disponible en el ID: " + id));
    }

    @PostMapping
    public Experience save(@RequestBody Experience experience) {
        return experienceService.save(experience);
    }

    @PutMapping("/{id}")
    public Experience update(@PathVariable("id") Long id, @RequestBody Experience experience) {
        experience.setId(id);

        return experienceService.save(experience);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable("id") Long id) {
        experienceService.deleteById(id);
    }
}
