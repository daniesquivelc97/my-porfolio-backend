package com.portfolio.my_portfolio_backend.rest;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.portfolio.my_portfolio_backend.model.Skill;
import com.portfolio.my_portfolio_backend.service.ISkillService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/skill")
@RequiredArgsConstructor
public class SkillRestController {

    private final ISkillService skillService;

    @GetMapping("/all")
    public List<Skill> getAllSkills() {
        return skillService.findAll();
    }

    @GetMapping("/{id}")
    public Skill getSkillById(@PathVariable("id") Long id) {
        return skillService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Habilidad no disponible en el ID: " + id));
    }

    @GetMapping("/personal-info/{personalInfoId}")
    public List<Skill> getSkillsByPersonalInfoId(@PathVariable("personalInfoId") Long personalInfoId) {
        return skillService.findByPersonalInfoId(personalInfoId);
    }

    @PostMapping
    public ResponseEntity<Skill> createSkill(@RequestBody Skill skill) {
        Skill newSkill = skillService.save(skill);

        return new ResponseEntity<>(newSkill, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public Skill updateSkill(@PathVariable("id") Long id, @RequestBody Skill skill) {
        skill.setId(id);

        return skillService.save(skill);
    }

    @DeleteMapping("/{id}")
    public void deleteSkillById(@PathVariable("id") Long id) {
        skillService.deleteById(id);
    }
}
