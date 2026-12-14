package com.portfolio.my_portfolio_backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.PathVariable;

import com.portfolio.my_portfolio_backend.model.Skill;

public interface ISkillRepository {
    Skill save(Skill skill);

    Optional<Skill> findById(@PathVariable("id") Long id);

    List<Skill> findAll();

    void deleteById(Long id);

    List<Skill> findByPersonalInfoId(@PathVariable("id") Long personalInfoId);
}
