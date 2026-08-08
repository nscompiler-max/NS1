package com.example.Ns.repository;

import com.example.Ns.entity.Course;
import com.example.Ns.enums.Track;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByTrack(Track track);
}
