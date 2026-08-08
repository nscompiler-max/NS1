package com.example.Ns.controller;

import com.example.Ns.entity.CodingProblem;
import com.example.Ns.entity.Course;
import com.example.Ns.repository.CodingProblemRepository;
import com.example.Ns.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class LearningController {

    private final CourseRepository courseRepository;
    private final CodingProblemRepository codingProblemRepository;

    @GetMapping("/roadmaps")
    public ResponseEntity<List<RoadmapDto>> getRoadmaps() {
        List<RoadmapDto> roadmaps = courseRepository.findAll().stream().map(course -> new RoadmapDto(
                course.getId(),
                course.getTitle(),
                course.getDescription(),
                course.getDurationWeeks() == null ? "Flexible" : course.getDurationWeeks() + " weeks",
                course.getRoadmap() == null ? "No roadmap details available." : course.getRoadmap()
        )).toList();

        return ResponseEntity.ok(roadmaps);
    }

    @GetMapping("/practice")
    public ResponseEntity<List<PracticeProblemDto>> getPracticeProblems() {
        List<PracticeProblemDto> problems = codingProblemRepository.findByIsPublicTrue().stream().map(problem -> new PracticeProblemDto(
                problem.getId(),
                problem.getTitle(),
                problem.getStatement(),
                problem.getDifficulty() == null ? "UNKNOWN" : problem.getDifficulty().name(),
                "Coding Practice"
        )).toList();

        return ResponseEntity.ok(problems);
    }

    public static record RoadmapDto(Long id, String title, String description, String duration, String summary) {
    }

    public static record PracticeProblemDto(Long id, String title, String description, String difficulty, String category) {
    }
}
