package ru.shift.userimporter.api.contoller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.shift.userimporter.api.dto.ErrorResponse;
import ru.shift.userimporter.api.dto.PersonDto;
import ru.shift.userimporter.api.dto.PersonRequest;
import ru.shift.userimporter.api.error.ResourceNotFoundException;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/person")
public class PersonController {

    @ExceptionHandler(ResourceNotFoundException.class)// будет перехватывать все такие исключения во всех контроллерах
    public ResponseEntity<?> handleResourceNotFoundException (ResourceNotFoundException ex){
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.NOT_FOUND.value(), LocalDateTime.now(), )
    }

    @PostMapping
    public void createPerson(@RequestBody PersonRequest personRequest){
    }

    @GetMapping
    public PersonDto getPerson(@RequestParam Integer id){
        throw new ResourceNotFoundException("пользователь не найден");
    }
}
