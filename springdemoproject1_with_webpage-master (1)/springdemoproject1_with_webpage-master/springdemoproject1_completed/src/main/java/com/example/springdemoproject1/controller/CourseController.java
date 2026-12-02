package com.example.springdemoproject1.controller;

import com.example.springdemoproject1.entity.Course;
import com.example.springdemoproject1.repository.CourseRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseRepository courseRepository;

    public CourseController(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }


    @GetMapping
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }


    @PostMapping
    public ResponseEntity<Course> addCourse(@RequestBody Course course) {
        Course savedCourse = courseRepository.save(course);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCourse);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
        return courseRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable Long id,
                                                @RequestBody Course updatedCourse) {
        return courseRepository.findById(id).map(course -> {
            course.setCourseName(updatedCourse.getCourseName());
            course.setDescription(updatedCourse.getDescription());
            course.setDuration(updatedCourse.getDuration());

            Course savedCourse = courseRepository.save(course);
            return ResponseEntity.ok(savedCourse);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        if (!courseRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        courseRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
//package com.example.courseregistrationproject.Controller;
//
//
//import com.example.courseregistrationproject.Model.Course;
//import com.example.courseregistrationproject.Model.StudentRegister;
//import com.example.courseregistrationproject.Service.CourseService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.repository.query.Param;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//public class CourseController {
//    @Autowired
//    CourseService courseService;
//    @GetMapping("/courses")
//    public List<Course> getCourseList(){
//        return courseService.getcourselist();
//    }
//    @GetMapping("/students")
//    public List<StudentRegister> getStudentList(){
//        return courseService.getstudentregisterlist();
//    }
//    @PostMapping("/register/")
//    public String addStudent(@RequestParam("username") String username,
//                             @RequestParam("useremail") String useremail,
//                             @RequestParam("coursename") String coursename){
//        return courseService.addStudent(username,useremail,coursename);
//    }
//
//    @PutMapping("/update/{id}")
//    public String updateStudent(@PathVariable int id,
//                                @RequestParam("username") String username,
//                                @RequestParam("useremail") String useremail,
//                                @RequestParam("coursename") String coursename) {
//        return courseService.updateStudent(id, username, useremail, coursename);
//    }
//
//    @DeleteMapping("/delete/{id}")
//    public String deleteStudent(@PathVariable int id) {
//        return courseService.deleteStudent(id);
//    }
//
//
//
//}