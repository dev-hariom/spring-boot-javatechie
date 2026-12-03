package com.devhari.dto;

import com.devhari.annotations.CourseTypeValidation;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseRequestDTO {

    @NotBlank(message = "course name must be provided")
    private String courseName;
    private String instructorName;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    private Date startDate;

    @CourseTypeValidation(enumClass = CourseType.class,
            ignoreCase = false,
            message = "Invalid value. Must be one of the LIVE or RECORDING")
    private String courseType;
    private double fee;
    private boolean isCertificateAvailable;
}
