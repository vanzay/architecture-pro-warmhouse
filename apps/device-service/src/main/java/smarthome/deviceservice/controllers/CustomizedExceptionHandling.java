package smarthome.deviceservice.controllers;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import smarthome.deviceservice.exceptions.DeviceNotFoundException;

@ControllerAdvice
@Slf4j
public class CustomizedExceptionHandling extends ResponseEntityExceptionHandler {

    @ExceptionHandler(DeviceNotFoundException.class)
    public ResponseEntity<?> handleException(DeviceNotFoundException ex, WebRequest webRequest) {
        log.error("API exception", ex);
        return ResponseEntity.notFound().build();
    }
}
