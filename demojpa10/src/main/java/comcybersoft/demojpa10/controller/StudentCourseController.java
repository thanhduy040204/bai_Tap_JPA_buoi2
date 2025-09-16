package comcybersoft.demojpa10.controller;

import comcybersoft.demojpa10.entity.Course;
import comcybersoft.demojpa10.entity.Student;
import comcybersoft.demojpa10.repository.CourseRepository;
import comcybersoft.demojpa10.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping
public class StudentCourseController {
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @PostMapping("/students")
    public Student createStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }
    @PostMapping("/courses")
    public Course createCourse(@RequestBody Course course) {
        return courseRepository.save(course);
    }

    @PostMapping("/students/{id}/courses/{courseId}")
    public Student registerCourse(@PathVariable int id, @PathVariable int courseId) {
        Student student = studentRepository.findById(id).orElseThrow();
        Course course = courseRepository.findById(courseId).orElseThrow();

        student.getCourses().add(course);
        return studentRepository.save(student);
    }

    @GetMapping("/students/{id}/courses")
    public Set<Course> getCoursesByStudent(@PathVariable int id) {
        Student student = studentRepository.findById(id).orElseThrow();
        return student.getCourses();
    }
}
