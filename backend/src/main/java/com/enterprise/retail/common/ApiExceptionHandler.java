package com.enterprise.retail.common;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.List;
@RestControllerAdvice
public class ApiExceptionHandler {
  public record ErrorResponse(Instant timestamp,int status,String error,String message,String path,List<String> validationErrors){}
  private ResponseEntity<ErrorResponse> response(HttpStatus status,String message,HttpServletRequest req,List<String> errors){
    return ResponseEntity.status(status).body(new ErrorResponse(Instant.now(),status.value(),status.getReasonPhrase(),message,req.getRequestURI(),errors));
  }
  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<ErrorResponse> notFound(ResourceNotFoundException ex,HttpServletRequest req){return response(HttpStatus.NOT_FOUND,ex.getMessage(),req,List.of());}
  @ExceptionHandler(DuplicateResourceException.class)
  public ResponseEntity<ErrorResponse> duplicate(DuplicateResourceException ex,HttpServletRequest req){return response(HttpStatus.CONFLICT,ex.getMessage(),req,List.of());}
  @ExceptionHandler({BadRequestException.class,InsufficientStockException.class})
  public ResponseEntity<ErrorResponse> badRequest(RuntimeException ex,HttpServletRequest req){return response(ex instanceof InsufficientStockException?HttpStatus.CONFLICT:HttpStatus.BAD_REQUEST,ex.getMessage(),req,List.of());}
  @ExceptionHandler(AccessDeniedException.class)
  public ResponseEntity<ErrorResponse> denied(AccessDeniedException ex,HttpServletRequest req){return response(HttpStatus.FORBIDDEN,"Access denied",req,List.of());}
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ErrorResponse> validation(MethodArgumentNotValidException ex,HttpServletRequest req){
    List<String> errors=ex.getBindingResult().getFieldErrors().stream().map(e->e.getField()+": "+e.getDefaultMessage()).toList();
    return response(HttpStatus.BAD_REQUEST,"Request validation failed",req,errors);
  }
  @ExceptionHandler(ConstraintViolationException.class)
  public ResponseEntity<ErrorResponse> constraint(ConstraintViolationException ex,HttpServletRequest req){return response(HttpStatus.BAD_REQUEST,ex.getMessage(),req,List.of());}
  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorResponse> unexpected(Exception ex,HttpServletRequest req){return response(HttpStatus.INTERNAL_SERVER_ERROR,"An unexpected error occurred",req,List.of());}
  public static class ResourceNotFoundException extends RuntimeException{public ResourceNotFoundException(String m){super(m);}}
  public static class BadRequestException extends RuntimeException{public BadRequestException(String m){super(m);}}
  public static class DuplicateResourceException extends RuntimeException{public DuplicateResourceException(String m){super(m);}}
  public static class InsufficientStockException extends RuntimeException{public InsufficientStockException(String m){super(m);}}
}
