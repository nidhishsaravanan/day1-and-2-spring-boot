package com.academy.portal.service;

import com.academy.portal.model.Trainee;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class TraineeRegistryService {

    private final List<Trainee> trainees = new ArrayList<>(List.of(
            new Trainee(101, "Ananya Sharma", "Spring Boot"),
            new Trainee(102, "Karthik Nair", "Microservices"),
            new Trainee(103, "Meera Patel", "Cloud Native")
    ));

    public List<Trainee> listAllTrainees() {
        return List.copyOf(trainees);
    }

    public Trainee findByRollNumber(int rollNumber) {
        return trainees.stream()
                .filter(trainee -> trainee.getRollNumber() == rollNumber)
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Trainee not found with roll number: " + rollNumber));
    }

    public Trainee registerTrainee(Trainee trainee) {
        boolean duplicateExists = trainees.stream()
                .anyMatch(existing -> existing.getRollNumber() == trainee.getRollNumber());
        if (duplicateExists) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Trainee already exists with roll number: " + trainee.getRollNumber());
        }
        trainees.add(trainee);
        return trainee;
    }

    public Trainee modifyTrainee(Trainee updatedTrainee) {
        for (int index = 0; index < trainees.size(); index++) {
            if (trainees.get(index).getRollNumber() == updatedTrainee.getRollNumber()) {
                trainees.set(index, updatedTrainee);
                return updatedTrainee;
            }
        }
        throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Cannot update missing trainee with roll number: " + updatedTrainee.getRollNumber());
    }

    public void removeByRollNumber(int rollNumber) {
        boolean removed = trainees.removeIf(trainee -> trainee.getRollNumber() == rollNumber);
        if (!removed) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Cannot delete missing trainee with roll number: " + rollNumber);
        }
    }
}
