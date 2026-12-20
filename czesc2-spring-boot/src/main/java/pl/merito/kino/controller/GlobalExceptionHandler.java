package pl.merito.kino.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import org.springframework.web.servlet.ModelAndView;
import pl.merito.kino.exception.FilmNotFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(FilmNotFoundException.class)
    public ModelAndView handleFilmNotFound(FilmNotFoundException exception,
                                           HttpServletRequest request) {
        log.warn("Film not found for {}: {}", request.getRequestURI(), exception.getMessage());
        return errorView(HttpStatus.NOT_FOUND, exception.getMessage(), request.getRequestURI());
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ModelAndView handleUnknownResource(NoResourceFoundException exception,
                                              HttpServletRequest request) {
        log.warn("Unknown resource requested: {}", request.getRequestURI());
        return errorView(HttpStatus.NOT_FOUND, "Nie znaleziono żądanego adresu.", request.getRequestURI());
    }

    @ExceptionHandler(Exception.class)
    public ModelAndView handleUnexpected(Exception exception, HttpServletRequest request) {
        log.error("Unexpected error while handling {}", request.getRequestURI(), exception);
        return errorView(HttpStatus.INTERNAL_SERVER_ERROR,
                "Wystąpił nieoczekiwany błąd serwera.", request.getRequestURI());
    }

    private ModelAndView errorView(HttpStatus status, String message, String path) {
        ModelAndView view = new ModelAndView("error/" + status.value());
        view.setStatus(status);
        view.addObject("status", status.value());
        view.addObject("error", status.getReasonPhrase());
        view.addObject("message", message);
        view.addObject("path", path);
        return view;
    }
}
