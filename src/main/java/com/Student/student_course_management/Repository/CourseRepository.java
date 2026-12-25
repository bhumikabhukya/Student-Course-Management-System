package com.Student.student_course_management.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Student.student_course_management.entity.Course;

public interface CourseRepository
        extends JpaRepository<Course, Long> {

}