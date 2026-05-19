package com.REST_API.rest.apiProject.StudentDto;

import lombok.Data;

@Data
public class StudentDto {

    private long  id;
    private String name;
    private String email;
    private String course;

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getCourse() {
        return course;
    }

    public void setId(long id) {
        this.id = id;
    }

    public StudentDto(long id, String name, String email, String course) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}
