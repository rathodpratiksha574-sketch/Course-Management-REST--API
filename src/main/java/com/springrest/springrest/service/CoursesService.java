package com.springrest.springrest.service;

import com.springrest.springrest.entities.Course;

import java.util.List;

  public interface CoursesService {
    public List<Course> getCourses();

    public Course getCourse(long courseId);

     public  Course addCourse(Course course);

     public   Course updateService(Course course);

     public   void deleteCourse(long parseLong);
}
