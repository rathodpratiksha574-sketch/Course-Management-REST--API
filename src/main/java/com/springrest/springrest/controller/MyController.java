package com.springrest.springrest.controller;

import com.springrest.springrest.entities.Course;
import com.springrest.springrest.service.CoursesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MyController {

    @Autowired
    private CoursesService coursesService;

    @GetMapping("/home")
    public String home() {
        return "this is home page";
    }

    //Get the courses
    @GetMapping("/courses")
    public List<Course> getCourses(){
        return this.coursesService.getCourses();
    }

    @GetMapping("/courses/{courseId}")
    public Course geCourse(@PathVariable String courseId) {
       return this.coursesService.getCourse(Long.parseLong(courseId));
    }

    //ADD
    @PostMapping("/courses" )
    public Course addCourses(@RequestBody Course course){
        return this.coursesService.addCourse(course);
    }


    //UPDATE
    @PutMapping("/courses")
    public Course updateCourse(@RequestBody Course course){
        return this.coursesService.updateService(course);
    }

     //DELETE THE COURSE
    @DeleteMapping("/courses/{coursesId}")
    public ResponseEntity<HttpStatus> deleteCourse(@PathVariable String courseId){
        try{
            this.coursesService.deleteCourse(Long.parseLong(courseId));
            return new ResponseEntity<>(HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }



}
