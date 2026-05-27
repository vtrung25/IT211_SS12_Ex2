package btvn.it211_ss12_ex2.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import btvn.it211_ss12_ex2.model.Course;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {

    private static final Logger logger = LoggerFactory.getLogger(CourseService.class);

    private final List<Course> courses = new ArrayList<>();
    private Long currentId = 1L;

    public CourseService() {
        courses.add(new Course(currentId++, "Java Core", "Nguyen Van A", 40, 3000000.0));
        courses.add(new Course(currentId++, "Spring Boot", "Tran Van B", 50, 4500000.0));
    }

    public List<Course> getAllCourses() {
        return courses;
    }

    public Course getCourseById(Long id) {
        return courses.stream()
                .filter(course -> course.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {
                    logger.warn("Không tìm thấy Course với id: {}", id);
                    return new RuntimeException("Không tìm thấy Course với id: " + id);
                });
    }

    public Course createCourse(Course course) {
        course.setId(currentId++);
        courses.add(course);

        logger.info("Tạo mới khóa học thành công: id={}, courseName={}",
                course.getId(), course.getCourseName());

        return course;
    }

    public Course updateCourse(Long id, Course newCourse) {
        Course existingCourse = getCourseById(id);

        existingCourse.setCourseName(newCourse.getCourseName());
        existingCourse.setInstructor(newCourse.getInstructor());
        existingCourse.setDurationHours(newCourse.getDurationHours());
        existingCourse.setFee(newCourse.getFee());

        logger.info("Cập nhật khóa học thành công: id={}, courseName={}",
                existingCourse.getId(), existingCourse.getCourseName());

        return existingCourse;
    }

    public void deleteCourse(Long id) {
        Course course = getCourseById(id);
        courses.remove(course);
    }
}
