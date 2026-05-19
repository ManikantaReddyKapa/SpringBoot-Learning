package com.REST_API.rest.apiProject.StudentService;

import com.REST_API.rest.apiProject.StudentDto.StudentDto;

public interface StudentService {
    String createStudent(StudentDto studentDto);

    StudentDto getStudentById(long id);

    void deleteStudent(long id);

    StudentDto updateStudent(StudentDto update, long id);
}
