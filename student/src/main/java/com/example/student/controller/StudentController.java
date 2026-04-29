package com.example.learner.controller;

import com.example.learner.model.Learner;
import com.example.learner.service.LearnerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/learners")
@RequiredArgsConstructor
public class LearnerController {

    private final LearnerService learnerService;

    @PostMapping
    public ResponseEntity<Learner> createLearner(@RequestBody Learner learner) {
        Learner createdLearner = learnerService.createLearner(learner);
        return new ResponseEntity<>(createdLearner, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Learner>> getAllLearners() {
        List<Learner> learners = learnerService.getAllLearners();
        return new ResponseEntity<>(learners, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Learner> getLearnerById(@PathVariable int id) {
        Learner learner = learnerService.getLearnerById(id);
        return new ResponseEntity<>(learner, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Learner> updateLearner(@PathVariable int id, @RequestBody Learner learner) {
        Learner updatedLearner = learnerService.updateLearner(id, learner);
        return new ResponseEntity<>(updatedLearner, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLearner(@PathVariable int id) {
        learnerService.deleteLearner(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
