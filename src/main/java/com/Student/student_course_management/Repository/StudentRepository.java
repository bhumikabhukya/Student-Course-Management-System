package com.Student.student_course_management.Repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Student.student_course_management.entity.Student;

public interface StudentRepository
        extends JpaRepository<Student, Long> {

    List<Student> findByCourse_CourseId(Long courseId);

}