package com.chispitas.chispitas.controller;

import com.chispitas.chispitas.domain.User;
import com.chispitas.chispitas.exception.ErrorDTO;
import com.chispitas.chispitas.exception.UserNotFoundException;
import com.chispitas.chispitas.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.List;

@RestController

public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/users")
    public ResponseEntity<List<User>> getUsers() {
        List<User> users = userService.findAll();
        return ResponseEntity.ok(users);
    }

    @PostMapping("/users")
    public ResponseEntity<User> addUser(@Valid @RequestBody User user) {
        return new ResponseEntity<>(userService.addUser(user), HttpStatus.CREATED);
    }

    @GetMapping("/users/{id}")
    public User getUser(@PathVariable long id) throws UserNotFoundException {
        return userService.findById(id);
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<User> modifyUser(@PathVariable long id, @Valid @RequestBody User user) throws UserNotFoundException {
        User newUser = userService.modifyUser(id, user);
        return ResponseEntity.ok(newUser);
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable long id) throws UserNotFoundException {
        userService.deleteUserById(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDTO> handleException(Exception e) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(500);
        errorDTO.setErrorMessage("Error interno del servidor");
        return new ResponseEntity<>(errorDTO, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDTO> handleBadError(MethodArgumentNotValidException ex) {
        ErrorDTO dto = new ErrorDTO();
        dto.setErrorCode(400);
        dto.setErrorMessage("Usuario no válido");

        ex.getBindingResult().getAllErrors().forEach(error ->{
            FieldError fieldError = (FieldError) error;
            dto.getErrors().put(fieldError.getField(), fieldError.getDefaultMessage());
        });

        return new ResponseEntity<>(dto, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorDTO> handleHttpMessageNotReadableException(HttpMessageNotReadableException e) {
        ErrorDTO errorJson = new ErrorDTO();
        errorJson.setErrorCode(400);
        errorJson.setErrorMessage("Error usuario no válido");
        return new ResponseEntity<>(errorJson, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleUserNotFoundException(UserNotFoundException e) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(404);
        errorDTO.setErrorMessage("Este usuario no existe");
        return new ResponseEntity<>(errorDTO, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorDTO> handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException e) {
        ErrorDTO errorABC = new ErrorDTO();
        errorABC.setErrorCode(400);
        errorABC.setErrorMessage("Error usuario no válido");
        return new ResponseEntity<>(errorABC, HttpStatus.BAD_REQUEST);
    }
}
