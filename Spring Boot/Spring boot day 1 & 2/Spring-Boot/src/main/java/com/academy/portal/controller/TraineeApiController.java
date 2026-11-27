package com.academy.portal.controller;

import com.academy.portal.model.Trainee;
import com.academy.portal.service.TraineeRegistryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class TraineeApiController {

    private final TraineeRegistryService traineeRegistryService;

    public TraineeApiController(TraineeRegistryService traineeRegistryService) {
        this.traineeRegistryService = traineeRegistryService;
    }

    @GetMapping
    public List<Trainee> fetchAllTrainees() {
        return traineeRegistryService.listAllTrainees();
    }

    @GetMapping("/{rollNo}")
    public Trainee fetchTraineeByRollNo(@PathVariable("rollNo") int rollNo) {
        return traineeRegistryService.findByRollNumber(rollNo);
    }

    @PostMapping
    public ResponseEntity<String> createTrainee(@RequestBody Trainee trainee) {
        traineeRegistryService.registerTrainee(trainee);
        return ResponseEntity.status(HttpStatus.CREATED).body("Trainee record added successfully");
    }

    @PutMapping
    public ResponseEntity<String> updateTrainee(@RequestBody Trainee trainee) {
        traineeRegistryService.modifyTrainee(trainee);
        return ResponseEntity.ok("Trainee record updated successfully");
    }

    @DeleteMapping("/{rollNo}")
    public ResponseEntity<String> deleteTrainee(@PathVariable("rollNo") int rollNo) {
        traineeRegistryService.removeByRollNumber(rollNo);
        return ResponseEntity.ok("Trainee record deleted successfully");
    }
}
