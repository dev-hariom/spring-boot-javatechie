package com.devhari.controller;

import com.devhari.dto.CourseRequestDTO;
import com.devhari.dto.CourseResponseDTO;
import com.devhari.dto.ServiceResponse;
import com.devhari.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/course")
@Slf4j
public class CourseController {

    private CourseService service;

    public CourseController(CourseService service){
        this.service = service;
    }

    @PostMapping
    public ServiceResponse<CourseResponseDTO> addCourse(@RequestBody @Valid CourseRequestDTO course){
        return new ServiceResponse<>(HttpStatus.CREATED, service.addCourse(course));
    }

    @Operation(summary = "find course by courseId")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "course found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = CourseResponseDTO.class))),
                    @ApiResponse(responseCode = "400", description = "validation error",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ServiceResponse.class)))

    })
    @GetMapping("/{courseId}")
    public ServiceResponse<CourseResponseDTO> findCourse(@PathVariable String courseId){
        return new ServiceResponse<>( HttpStatus.OK, service.findCourse(Integer.parseInt(courseId)));
    }

    @GetMapping
    public ServiceResponse<List<CourseResponseDTO>> findAllCourses(){
        return new ServiceResponse<>(HttpStatus.OK, service.findAllCourse());
    }

    @GetMapping("/log")
    public String logging(){
        log.trace("trace message");
        log.debug("debug message");
        log.info("info message");
        log.warn("warn message");
        log.error("error message");

        return "logging level and message printed";
    }
}
