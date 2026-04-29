package com.example.learner.service;

import com.example.learner.model.Learner;

import java.util.List;

public interface LearnerService {
    Learner createLearner(Learner learner);
    List<Learner> getAllLearners();
    Learner getLearnerById(int id);
    Learner updateLearner(int id, Learner learner);
    void deleteLearner(int id);
}
