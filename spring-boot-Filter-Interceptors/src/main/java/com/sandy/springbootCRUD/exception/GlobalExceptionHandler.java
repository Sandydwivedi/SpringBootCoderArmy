package com.sandy.springbootCRUD.exception;


import com.sandy.springbootCRUD.DTO.ExceptionResponseDTO;
import com.sandy.springbootCRUD.DTO.ValidationExceptionResponseDTO;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ValidationException;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestControllerAdvice
public class GlobalExceptionHandler {

    // mera khud ka exception
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ExceptionResponseDTO> handleResourceNotFoundException
    (ResourceNotFoundException ex, HttpServletRequest request){

        // convert Response to ExceptionResponseDTO
        ExceptionResponseDTO exceptionResponseDTO = new ExceptionResponseDTO(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                ex.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(exceptionResponseDTO);
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ExceptionResponseDTO> handleDuplicateResourceException
            (DuplicateResourceException ex, HttpServletRequest request){

        ExceptionResponseDTO exceptionResponseDTO = new ExceptionResponseDTO(
                LocalDateTime.now(),
                HttpStatus.CONFLICT.value(),
                HttpStatus.CONFLICT.getReasonPhrase(),
                ex.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(exceptionResponseDTO);
    }



    // level1
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponseDTO> handleGenericException
    (Exception ex ,  HttpServletRequest request) {

        ExceptionResponseDTO exceptionResponseDTO = new ExceptionResponseDTO(
                LocalDateTime.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                ex.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(exceptionResponseDTO);
    }

     // level 2 if level 1 nhi kr paaya handle tab
    // field not found error ya exception yaha handle hoga
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ExceptionResponseDTO> handleRuntimeException
    (RuntimeException ex, HttpServletRequest request){
        ExceptionResponseDTO exceptionResponseDTO = new ExceptionResponseDTO(
                LocalDateTime.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                ex.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(exceptionResponseDTO);
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationExceptionResponseDTO>
    handleMethodArgumentNotValidException(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        /*
         * STEP 1: Create a Map to store validation errors.
         *
         * Key   = Field name (email, name, age)
         * Value = Validation error message
         *
         * Example:
         * {
         *     "email": "Email must be valid",
         *     "name": "Name cannot be blank"
         * }
         *
         * We use Map because we want to associate every field
         * with its respective validation error message.
         */

        Map<String, String> fieldErrors = new HashMap<>();


        /*
         * STEP 2: Get all field-level validation errors.
         *
         * ex.getBindingResult()
         *     -> Gives the result of Spring's validation process.
         *
         * getFieldErrors()
         *     -> Returns a List<FieldError> containing errors
         *        for fields that failed validation.
         *
         * FieldError contains information about:
         * 1. Which field has an error.
         * 2. What validation message was generated.
         * 3. What rejected value was provided.
         */

        List<FieldError> fieldErrorList =
                ex.getBindingResult().getFieldErrors();


        /*
         * STEP 3: There are 3 ways to iterate over a List
         * and put its elements into our Map.
         */


        // APPROACH 1: Traditional for loop
        /*
         * We use an index (i) to access every element.
         *
         * get(i) returns the FieldError object at index i.
         *
         * Useful when we need index-based operations.
         */

    /*
    for (int i = 0; i < fieldErrorList.size(); i++) {

        FieldError fieldError = fieldErrorList.get(i);

        fieldErrors.put(
                fieldError.getField(),
                fieldError.getDefaultMessage()
        );
    }
    */


        // APPROACH 2: Enhanced for loop
        /*
         * No need to manage index manually.
         *
         * Java automatically picks each FieldError
         * from the List and assigns it to fieldError.
         *
         * Syntax:
         * for (DataType variable : collection)
         */

    /*
    for (FieldError fieldError : fieldErrorList) {

        fieldErrors.put(
                fieldError.getField(),
                fieldError.getDefaultMessage()
        );
    }
    */


        // APPROACH 3: Lambda expression with forEach()
        /*
         * forEach() is used to iterate over every element
         * of a Collection.
         *
         * error -> { ... }
         *
         * error = Current FieldError object.
         * ->    = Lambda operator.
         * { }   = Code to execute for every element.
         *
         * Java automatically passes each element to 'error'.
         *
         * Here we don't need to write any loop explicitly.
         */

        fieldErrorList.forEach(error -> {

            fieldErrors.put(
                    error.getField(),          // Map KEY: field name
                    error.getDefaultMessage()  // Map VALUE: error message
            );

        });


        /*
         * IMPORTANT LAMBDA NOTES:
         *
         * 1. Single statement:
         *
         * list.forEach(item -> System.out.println(item));
         *
         * 2. Multiple statements:
         *
         * list.forEach(item -> {
         *     System.out.println(item);
         *     System.out.println(item);
         * });
         *
         * 3. Parentheses () are used for method parameters
         *    or expression grouping, NOT as a replacement
         *    for the lambda statement block {}.
         *
         * 4. If there is only one lambda parameter,
         *    parentheses around the parameter are optional.
         */


        /*
         * STEP 4: Create our custom Validation Response DTO.
         *
         * Instead of returning Spring's default error response,
         * we return our own structured JSON response.
         *
         * BAD_REQUEST = HTTP 400
         * This is appropriate when request validation fails.
         */

        ValidationExceptionResponseDTO validationExceptionResponseDTO =
                new ValidationExceptionResponseDTO(
                        LocalDateTime.now(),
                        HttpStatus.BAD_REQUEST.value(),
                        HttpStatus.BAD_REQUEST.getReasonPhrase(),
                        "Validation Failed",
                        request.getRequestURI(),
                        fieldErrors
                );


        /*
         * STEP 5: Return the response with HTTP 400 status
         * and our custom DTO as the response body.
         */

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(validationExceptionResponseDTO);
    }
}
