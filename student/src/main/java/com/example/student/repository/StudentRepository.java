package com.example.learner.repository;

import com.example.learner.model.Learner;

import java.util.List;
import java.util.Optional;

public interface LearnerRepository {
    Learner save(Learner learner);
    List<Learner> findAll();
    Optional<Learner> findById(int id);
    int update(int id, Learner learner);
    int deleteById(int id);
}
