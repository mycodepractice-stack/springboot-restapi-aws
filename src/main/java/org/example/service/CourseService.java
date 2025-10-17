package org.example.service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBMapper;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBScanExpression;
import org.springframework.beans.factory.annotation.Autowired;

import org.example.model.Course;

@Service
public class CourseService {

    @Autowired
    private DynamoDBMapper dynamoDBMapper;

    // Create a new course
    public void addCourse(Course course) {
        dynamoDBMapper.save(course);
    }

    // Retrieve all courses
    public List<Course> getAllCourses() {
        return dynamoDBMapper.scan(Course.class, new DynamoDBScanExpression());
    }

    // Retrieve a course by id
    public Optional<Course> getCourseById(int id) {
        Course course = dynamoDBMapper.load(Course.class, id);
        return Optional.ofNullable(course);
    }

    // Update a course
    public boolean updateCourse(int id, Course newCourse) {
        if (getCourseById(id).isPresent()) {
            dynamoDBMapper.save(newCourse);
            return true;
        }
        return false;
    }

    // Delete a course by id
    public boolean deleteCourse(int id) {
        Optional<Course> courseOpt = getCourseById(id);
        if (courseOpt.isPresent()) {
            dynamoDBMapper.delete(courseOpt.get());
            return true;
        }
        return false;
    }
}