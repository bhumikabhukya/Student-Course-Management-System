
package com.Student.student_course_management.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.Student.student_course_management.Repository.CourseRepository;
import com.Student.student_course_management.entity.Course;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    // Add Course
    public Course addCourse(Course course) {
        return courseRepository.save(course);
    }

    // Get All Courses
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    // Get Course By ID
    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Course not found: " + id));
    }

    // Update Course
    public Course updateCourse(Long id, Course newCourse) {
        Course oldCourse = getCourseById(id);

        oldCourse.setCourseName(newCourse.getCourseName());
        oldCourse.setDuration(newCourse.getDuration());
        oldCourse.setCourseFee(newCourse.getCourseFee());

        return courseRepository.save(oldCourse);
    }

    // Delete Course
    public String deleteCourse(Long id) {
        Course course = getCourseById(id);
        courseRepository.delete(course);

        return "Course deleted successfully";
    }
}
