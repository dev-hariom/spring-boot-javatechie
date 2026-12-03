package com.devhari.handler;

import com.devhari.dto.ErrorDTO;
import com.devhari.dto.ServiceResponse;
import com.devhari.exception.BusinessException;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    //MethodArgumentNotValidException
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ApiResponse(responseCode = "400",
    description = "validation error",
    content = @Content(mediaType = "application/json",
    schema = @Schema(implementation = ServiceResponse.class)))
    public ServiceResponse<Void> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception){
        ServiceResponse<Void> serviceResponse = new ServiceResponse<>();
        List<ErrorDTO> errorList = new ArrayList<>();
        exception.getBindingResult().getFieldErrors().forEach(error -> errorList.add(new ErrorDTO(error.getDefaultMessage())));
        serviceResponse.setError(errorList);
        serviceResponse.setStatus(HttpStatus.BAD_REQUEST);
        return serviceResponse;
    }

    //BusinessException
    @ExceptionHandler(BusinessException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ServiceResponse<Void> handleBusinessException(BusinessException exception){
        ServiceResponse<Void> serviceResponse = new ServiceResponse<>();
        List<ErrorDTO> errorList = new ArrayList<>();
        errorList.add(new ErrorDTO(exception.getMessage()));
        serviceResponse.setError(errorList);
        serviceResponse.setStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        return serviceResponse;
    }
}
