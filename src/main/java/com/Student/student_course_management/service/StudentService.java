package com.Student.student_course_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Student.student_course_management.Repository.CourseRepository;
import com.Student.student_course_management.Repository.StudentRepository;
import com.Student.student_course_management.entity.Course;
import com.Student.student_course_management.entity.Student;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository,
                          CourseRepository courseRepository) {

        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public Student addStudent(Student student, Long courseId) {

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                    new RuntimeException("Course not found"));

        student.setCourse(course);

        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Student not found"));
    }

    public Student updateStudent(Long id,
                                 Student newStudent,
                                 Long courseId) {

        Student oldStudent = getStudentById(id);

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                    new RuntimeException("Course not found"));

        oldStudent.setStudentName(newStudent.getStudentName());
        oldStudent.setEmail(newStudent.getEmail());
        oldStudent.setPhone(newStudent.getPhone());
        oldStudent.setCourse(course);

        return studentRepository.save(oldStudent);
    }

    public String deleteStudent(Long id) {

        Student student = getStudentById(id);

        studentRepository.delete(student);

        return "Student deleted successfully";
    }

    public List<Student> getStudentsByCourse(Long courseId) {

        return studentRepository.findByCourse_CourseId(courseId);
    }
}