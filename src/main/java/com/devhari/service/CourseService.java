package com.devhari.service;

import com.devhari.dao.CourseRepository;
import com.devhari.dto.CourseRequestDTO;
import com.devhari.dto.CourseResponseDTO;
import com.devhari.entity.CourseEntity;
import com.devhari.exception.BusinessException;
import com.devhari.util.AppUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.StreamSupport;

@Service
@Slf4j
public class CourseService {

    @Autowired
    private CourseRepository repository;

    public CourseResponseDTO addCourse(CourseRequestDTO course){
        log.info("CourseService::addCourse::started");
        CourseEntity entity = AppUtils.convertRequestToEntity(course);
        entity.setStartDate(new Date());
        CourseEntity saveEntity = repository.save(entity);
        log.debug("CourseService::addCourse::saveEntity {}",AppUtils.logObject(saveEntity));
        return AppUtils.convertEntityToResponse(saveEntity);
    }

    public CourseResponseDTO findCourse(Integer courseId){
        CourseEntity entity = null;
        try{
            entity = repository.findById(courseId).orElseThrow(()-> new BusinessException("courseId " + courseId + " doesn't exist"));
            return AppUtils.convertEntityToResponse(entity);
        }catch (Exception exception){
            log.error("findCourse failed .... {} ", exception.getMessage());
            throw exception;
        }
    }

    public List<CourseResponseDTO> findAllCourse(){
        Iterable<CourseEntity> iterable = repository.findAll();
        return StreamSupport.stream(iterable.spliterator(), false).map(AppUtils::convertEntityToResponse).toList() ;
    }
}
