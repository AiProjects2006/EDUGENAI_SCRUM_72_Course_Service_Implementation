package com.ailearning.courseservice.dto.request;

import com.ailearning.courseservice.enums.CourseLevel;
import com.ailearning.courseservice.enums.CourseStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateCourseRequest {

    private Long subjectId;

    private Long creatorId;

    private String creatorName;

    private String creatorEmail;

    private String creatorAvatar;

    private String gradeLevel;

    @NotBlank
    private String title;

    private String description;

    private String thumbnailUrl;

    @NotNull
    private CourseLevel level;

    @NotNull
    private CourseStatus status;
}