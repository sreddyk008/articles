package org.example.articles.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ProblemDetail upstreamFailure() {
        return ProblemDetail
                .forStatusAndDetail(HttpStatus.BAD_GATEWAY,
                        "Unable to retrieve the author history");
    }
}
