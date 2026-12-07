package com.ailearning.courseservice.service.impl;

import com.ailearning.courseservice.dto.request.CreateCourseRequest;
import com.ailearning.courseservice.dto.request.UpdateCourseRequest;
import com.ailearning.courseservice.dto.response.CourseResponse;
import com.ailearning.courseservice.entity.Course;
import com.ailearning.courseservice.entity.Subject;
import com.ailearning.courseservice.exception.ResourceNotFoundException;
import com.ailearning.courseservice.repository.CourseRepository;
import com.ailearning.courseservice.repository.SubjectRepository;
import com.ailearning.courseservice.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final SubjectRepository subjectRepository;

    public CourseServiceImpl(CourseRepository courseRepository,
                             SubjectRepository subjectRepository) {

        this.courseRepository = courseRepository;
        this.subjectRepository = subjectRepository;
    }

    @Override
    public CourseResponse createCourse(CreateCourseRequest request) {

        Subject subject = subjectRepository.findById(request.getSubjectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Subject not found"));

        Course course = Course.builder()
                .subject(subject)
                .creatorId(request.getCreatorId())
                .creatorName(request.getCreatorName())
                .creatorEmail(request.getCreatorEmail())
                .creatorAvatar(request.getCreatorAvatar())
                .gradeLevel(request.getGradeLevel())
                .title(request.getTitle())
                .description(request.getDescription())
                .thumbnailUrl(request.getThumbnailUrl())
                .level(request.getLevel())
                .status(request.getStatus())
                .build();

        Course savedCourse = courseRepository.save(course);

        return mapToResponse(savedCourse);
    }

    @Override
    public List<CourseResponse> getAllCourses() {
<<<<<<< Updated upstream
=======
        String cacheKey = "course:v2:all";
        String cached = redisCacheService.get(cacheKey);
        if (cached != null && !cached.isBlank()) {
            try {
                log.info("Redis cache HIT for key [{}]", cacheKey);
                return objectMapper.readValue(cached, new TypeReference<List<CourseResponse>>() {});
            } catch (Exception e) {
                log.warn("Failed to deserialize cached courses: {}", e.getMessage());
            }
        }
>>>>>>> Stashed changes

        return courseRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CourseResponse getCourseById(Long courseId) {
<<<<<<< Updated upstream
=======
        String cacheKey = "course:v2:id:" + courseId;
        String cached = redisCacheService.get(cacheKey);
        if (cached != null && !cached.isBlank()) {
            try {
                log.info("Redis cache HIT for key [{}]", cacheKey);
                return objectMapper.readValue(cached, CourseResponse.class);
            } catch (Exception e) {
                log.warn("Failed to deserialize cached course: {}", e.getMessage());
            }
        }
>>>>>>> Stashed changes

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Course not found"));

        return mapToResponse(course);
    }

    @Override
    public List<CourseResponse> getCoursesBySubject(Long subjectId) {
<<<<<<< Updated upstream
=======
        String cacheKey = "course:v2:subject:" + subjectId;
        String cached = redisCacheService.get(cacheKey);
        if (cached != null && !cached.isBlank()) {
            try {
                log.info("Redis cache HIT for key [{}]", cacheKey);
                return objectMapper.readValue(cached, new TypeReference<List<CourseResponse>>() {});
            } catch (Exception e) {
                log.warn("Failed to deserialize cached courses by subject: {}", e.getMessage());
            }
        }
>>>>>>> Stashed changes

        return courseRepository.findBySubjectSubjectId(subjectId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<CourseResponse> getCoursesByCreator(Long creatorId) {
<<<<<<< Updated upstream
=======
        String cacheKey = "course:v2:creator:" + creatorId;
        String cached = redisCacheService.get(cacheKey);
        if (cached != null && !cached.isBlank()) {
            try {
                log.info("Redis cache HIT for key [{}]", cacheKey);
                return objectMapper.readValue(cached, new TypeReference<List<CourseResponse>>() {});
            } catch (Exception e) {
                log.warn("Failed to deserialize cached courses by creator: {}", e.getMessage());
            }
        }
>>>>>>> Stashed changes

        return courseRepository.findByCreatorId(creatorId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CourseResponse updateCourse(Long courseId,
                                       UpdateCourseRequest request) {

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Course not found"));

        if (request.getSubjectId() != null) {
            Subject subject = subjectRepository.findById(request.getSubjectId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Subject not found"));
            course.setSubject(subject);
        }

        course.setTitle(request.getTitle());
        course.setDescription(request.getDescription());
        course.setThumbnailUrl(request.getThumbnailUrl());
        course.setLevel(request.getLevel());
        course.setStatus(request.getStatus());
        if (request.getCreatorId() != null) {
            course.setCreatorId(request.getCreatorId());
        }
        if (request.getCreatorName() != null && !request.getCreatorName().isBlank()) {
            course.setCreatorName(request.getCreatorName());
        }
        if (request.getCreatorEmail() != null && !request.getCreatorEmail().isBlank()) {
            course.setCreatorEmail(request.getCreatorEmail());
        }
        if (request.getCreatorAvatar() != null) {
            course.setCreatorAvatar(request.getCreatorAvatar());
        }
        if (request.getGradeLevel() != null && !request.getGradeLevel().isBlank()) {
            course.setGradeLevel(request.getGradeLevel());
        }

        Course updatedCourse = courseRepository.save(course);

        return mapToResponse(updatedCourse);
    }

    @Override
    public void deleteCourse(Long courseId) {

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Course not found"));

        courseRepository.delete(course);
<<<<<<< Updated upstream
=======

        evictCourseCache(courseId, subjectId);
    }

    private void evictCourseCache(Long courseId, Long subjectId) {
        redisCacheService.delete("course:all");
        redisCacheService.delete("course:v2:all");
        if (courseId != null) {
            redisCacheService.delete("course:id:" + courseId);
            redisCacheService.delete("course:v2:id:" + courseId);
        }
        if (subjectId != null) {
            redisCacheService.delete("course:subject:" + subjectId);
            redisCacheService.delete("course:v2:subject:" + subjectId);
        }
        redisCacheService.deletePattern("course:creator:*");
        redisCacheService.deletePattern("course:v2:creator:*");
>>>>>>> Stashed changes
    }

    private CourseResponse mapToResponse(Course course) {

        return CourseResponse.builder()
                .courseId(course.getCourseId())
                .subjectId(course.getSubject().getSubjectId())
                .creatorId(course.getCreatorId())
                .creatorName(course.getCreatorName())
                .creatorEmail(course.getCreatorEmail())
                .creatorAvatar(course.getCreatorAvatar())
                .gradeLevel(course.getGradeLevel())
                .title(course.getTitle())
                .description(course.getDescription())
                .thumbnailUrl(course.getThumbnailUrl())
                .level(course.getLevel())
                .status(course.getStatus())
                .createdAt(course.getCreatedAt())
                .build();
    }

}