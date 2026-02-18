package com.javamatch.ui.error;

import com.javamatch.application.exception.AppValidationException;
import com.javamatch.application.exception.NotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ModelAndView handleNotFound(NotFoundException ex, HttpServletRequest request) {
        return build("error_404", HttpStatus.NOT_FOUND, "Not Found", safeMessage(ex, "Requested resource was not found."), request);
    }

    @ExceptionHandler(AppValidationException.class)
    public ModelAndView handleValidation(AppValidationException ex, HttpServletRequest request) {
        return build("error_generic", HttpStatus.BAD_REQUEST, "Bad Request", safeMessage(ex, "The request data is invalid."), request);
    }

    @ExceptionHandler(Exception.class)
    public ModelAndView handleGeneric(Exception ex, HttpServletRequest request) {
        return build("error_generic", HttpStatus.INTERNAL_SERVER_ERROR, "Server Error", safeMessage(ex, "Something went wrong."), request);
    }

    private ModelAndView build(String viewName,
                               HttpStatus status,
                               String title,
                               String message,
                               HttpServletRequest request) {
        ModelAndView modelAndView = new ModelAndView(viewName);
        modelAndView.setStatus(status);
        modelAndView.addObject("title", title);
        modelAndView.addObject("message", message);
        modelAndView.addObject("path", request == null ? "" : request.getRequestURI());
        return modelAndView;
    }

    private String safeMessage(Exception ex, String fallback) {
        if (ex == null || ex.getMessage() == null || ex.getMessage().isBlank()) {
            return fallback;
        }
        return ex.getMessage();
    }
}
