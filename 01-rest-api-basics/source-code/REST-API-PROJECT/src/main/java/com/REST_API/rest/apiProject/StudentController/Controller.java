package com.REST_API.rest.apiProject.StudentController;

import com.REST_API.rest.apiProject.StudentDto.StudentDto;
import com.REST_API.rest.apiProject.StudentService.StudentService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@AllArgsConstructor

public class Controller {


    StudentService studentService;

    @PostMapping("student/add")
    ResponseEntity<String> createStudent(@RequestBody StudentDto studentDto){

        return new ResponseEntity<>(studentService.createStudent(studentDto),HttpStatus.OK);



    }

    @GetMapping("student/get/{id}")
    ResponseEntity<Object> getStudentById(@PathVariable long id){

        try{
            return new ResponseEntity<>(studentService.getStudentById(id),HttpStatus.OK);

        }catch(ResponseStatusException e){

            return new ResponseEntity<>(e.getMessage(),e.getStatusCode());

        }

    }
@DeleteMapping("student/delete/{id}")
 ResponseEntity<String> deleteStudent(@PathVariable long id)
{
   try{
       studentService.deleteStudent(id);
    return new ResponseEntity<>("student deleted",HttpStatus.OK);

   } catch (ResponseStatusException e) {
       return new ResponseEntity<>(e.getMessage(),e.getStatusCode());
   }


}

@PutMapping("/student/upadate/{id}")
ResponseEntity<Object> updateStudent(@RequestBody StudentDto update, @PathVariable long id){

        try{
            return new ResponseEntity<>(studentService.updateStudent(update,id),HttpStatus.OK);
        }
        catch (ResponseStatusException e){

            return new ResponseEntity<>(e.getMessage(),e.getStatusCode());


        }
}


}
