package com.REST_API.rest.apiProject.StudentService;

import com.REST_API.rest.apiProject.StudentDto.StudentDto;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImp implements StudentService{

    List<StudentDto> DB=new ArrayList<>();


    @Override
    public String createStudent(StudentDto studentDto) {

        DB.add(studentDto);


        return "student created";
    }

    @Override
    public StudentDto getStudentById(long id) {
        StudentDto data=DB.stream()
                .filter(obj-> obj.getId()==id)
                .findFirst().orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"not found student with this Id"));

        return data;

    }

    @Override
    public void deleteStudent(long id) {
        StudentDto data=DB.stream().filter(n->n.getId()==id).findFirst()
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"not found student with this Id"));
        DB.remove(data);
    }

    @Override
    public StudentDto updateStudent(StudentDto update, long id) {
        StudentDto data=DB.stream().filter(n->n.getId()==id).findFirst()
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"not found student with this Id"));
        data.setId(update.getId());
        data.setName(update.getName());
        data.setEmail(update.getEmail());
        data.setCourse(update.getCourse());


        return data;
    }

}
