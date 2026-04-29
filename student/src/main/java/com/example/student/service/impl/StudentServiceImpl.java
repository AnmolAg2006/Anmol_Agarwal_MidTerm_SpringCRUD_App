package com.example.learner.service.impl;

import com.example.learner.exception.ResourceNotFoundException;
import com.example.learner.model.Learner;
import com.example.learner.repository.LearnerRepository;
import com.example.learner.service.LearnerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LearnerServiceImpl implements LearnerService {

    private final LearnerRepository learnerRepository;

    @Override
    public Learner createLearner(Learner learner) {
        if (learner.getName() == null || learner.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Learner name cannot be blank");
        }
        if (learner.getEmail() == null || learner.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Learner email cannot be blank");
        }
        if (learner.getCourse() == null || learner.getCourse().trim().isEmpty()) {
            throw new IllegalArgumentException("Learner course cannot be blank");
        }
        return learnerRepository.save(learner);
    }

    @Override
    public List<Learner> getAllLearners() {
        return learnerRepository.findAll();
    }

    @Override
    public Learner getLearnerById(int id) {
        return learnerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Learner not found with id: " + id));
    }

    @Override
    public Learner updateLearner(int id, Learner learner) {
        getLearnerById(id); // Check if exists
        learnerRepository.update(id, learner);
        return learner;
    }

    @Override
    public void deleteLearner(int id) {
        getLearnerById(id); // Check if exists
        learnerRepository.deleteById(id);
    }
}
