package com.springrest.springrest.service;

import com.springrest.springrest.dao.CourseDao;
import com.springrest.springrest.entities.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl implements CoursesService{

    @Autowired
    private CourseDao courseDao;



    //List<Course> list;
    public  CourseServiceImpl(){
     //   list=new ArrayList<>();
     //   list.add(new Course(124,"java","this course contain"));
     //   list.add(new Course(155,"spring boot" ,"this is spring boot"));

    }

    @Override
    public List<Course> getCourses() {
     //   return list
        return courseDao.findAll();
    }

    @Override
    public Course getCourse(long courseId) {

        // Course c=null;
        // for(Course course:list){
         //    if(course.getId()==courseId){
         //        c=course;
           //      break;
           //  }
        //}

        //return c;
        return courseDao.getOne(courseId);
    }

    @Override
    public Course addCourse(Course course) {
       // list.add(course);
        //  return course;
        courseDao.save(course);
        return course;
    }

    @Override
    public Course updateService(Course course) {

        //  list.forEach(e -> {
        //    if(e.getId() == course.getId()){
         //       e.setTitle(course.getTitle());
          //      e.setDescription(course.getDescription());
           // }
        //});

        courseDao.save(course);
        return course;
    }

    @Override
    public void deleteCourse(long parseLong) {
     //list=this.list.stream().filter(e->e.getId()!=parseLong).collect(Collectors.toList());
      Course entity =  courseDao.getOne(parseLong);
      courseDao.delete(entity);
    }
}
