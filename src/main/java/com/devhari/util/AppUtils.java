package com.devhari.util;

import com.devhari.dto.CourseRequestDTO;
import com.devhari.dto.CourseResponseDTO;
import com.devhari.dto.CourseType;
import com.devhari.entity.CourseEntity;
import com.devhari.exception.BusinessException;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.ObjectMapper;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Configuration
public class AppUtils {

    private static ObjectMapper mapper;

    public AppUtils(ObjectMapper mapper){
        AppUtils.mapper = mapper;
    }

    public static CourseEntity convertRequestToEntity(CourseRequestDTO courseRequestDTO){
        CourseEntity entity = new CourseEntity();
        entity.setCourseName(courseRequestDTO.getCourseName());
        entity.setCertificateAvailable(courseRequestDTO.isCertificateAvailable());
        entity.setCourseType(CourseType.valueOf(courseRequestDTO.getCourseType()));
        entity.setFee(courseRequestDTO.getFee());
        entity.setInstructorName(courseRequestDTO.getInstructorName());
        return entity;
    }

   public static CourseResponseDTO convertEntityToResponse(CourseEntity entity){
        CourseResponseDTO responseDTO = new CourseResponseDTO();
        responseDTO.setCourseId(entity.getCourseId());
        responseDTO.setCourseName(entity.getCourseName());
        responseDTO.setCertificateAvailable(entity.isCertificateAvailable());
        responseDTO.setCourseType(String.valueOf(entity.getCourseType()));
        responseDTO.setFee(entity.getFee());
        responseDTO.setInstructorName(entity.getInstructorName());
        return responseDTO;
    }

    public static String logObject(Object object){
       return mapper.writeValueAsString(object);
    }

    public static String getDateString(Date date){
        return new SimpleDateFormat("dd-MM-yyyy").format(date);
    }

    public static void validatePromoCode(String promoCode){
        List<String> promoCodeList = Arrays.asList("adfbba232","ouljh762","868cdho");
        if(!promoCodeList.contains(promoCode)){
            throw new BusinessException("Invalid Promo Code");
        }
    }
}
