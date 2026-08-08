package com.example.Ns.service;

import com.example.Ns.dto.CourseDto;
import com.example.Ns.entity.Course;
import com.example.Ns.enums.Track;
import com.example.Ns.exception.ResourceNotFoundException;
import com.example.Ns.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseDto createCourse(CourseDto dto) {
        Course course = Course.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .track(dto.getTrack())
                .durationWeeks(dto.getDurationWeeks())
                .roadmap(dto.getRoadmap())
                .build();

        return toDto(courseRepository.save(course));
    }

    public List<CourseDto> getAllCourses() {
        return courseRepository.findAll().stream().map(this::toDto).toList();
    }

    public List<CourseDto> seedCourses() {
        if (courseRepository.count() == 0) {
            courseRepository.saveAll(List.of(
                    Course.builder()
                            .title("Java Foundations")
                            .description("Core Java and backend programming concepts")
                            .track(Track.COMPUTER_SCIENCE)
                            .durationWeeks(4)
                            .roadmap("Week 1: Syntax\nWeek 2: OOP\nWeek 3: Collections\nWeek 4: Spring Boot")
                            .build(),
                    Course.builder()
                            .title("Embedded Systems Basics")
                            .description("Electronics and embedded programming fundamentals")
                            .track(Track.ELECTRONICS)
                            .durationWeeks(6)
                            .roadmap("Week 1: Circuits\nWeek 2: Microcontrollers\nWeek 3: Sensors\nWeek 4: Control Systems\nWeek 5: Protocols\nWeek 6: Projects")
                            .build()
            ));
        }
        return getAllCourses();
    }

    public List<CourseDto> getCoursesByTrack(Track track) {
        return courseRepository.findByTrack(track).stream().map(this::toDto).toList();
    }

    public CourseDto getCourse(Long id) {
        return toDto(courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", "id", id)));
    }

    public CourseDto updateCourse(Long id, CourseDto dto) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", "id", id));

        course.setTitle(dto.getTitle());
        course.setDescription(dto.getDescription());
        course.setTrack(dto.getTrack());
        course.setDurationWeeks(dto.getDurationWeeks());
        course.setRoadmap(dto.getRoadmap());

        return toDto(courseRepository.save(course));
    }

    public void deleteCourse(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", "id", id));
        courseRepository.delete(course);
    }

    private CourseDto toDto(Course course) {
        return CourseDto.builder()
                .id(course.getId())
                .title(course.getTitle())
                .description(course.getDescription())
                .track(course.getTrack())
                .durationWeeks(course.getDurationWeeks())
                .roadmap(course.getRoadmap())
                .build();
    }
}
