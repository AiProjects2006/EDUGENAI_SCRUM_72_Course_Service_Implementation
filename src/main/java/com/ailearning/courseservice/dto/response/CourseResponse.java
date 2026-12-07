package com.ailearning.courseservice.dto.response;

import com.ailearning.courseservice.enums.CourseLevel;
import com.ailearning.courseservice.enums.CourseStatus;
<<<<<<< Updated upstream
=======
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
>>>>>>> Stashed changes
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
<<<<<<< Updated upstream
=======
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
>>>>>>> Stashed changes
public class CourseResponse {

    private Long courseId;

    private Long subjectId;

    private Long creatorId;

    private String creatorName;

    private String creatorEmail;

    private String creatorAvatar;

    private String gradeLevel;

    private String title;

    private String description;

    private String thumbnailUrl;

    private CourseLevel level;

    private CourseStatus status;

    private LocalDateTime createdAt;
}