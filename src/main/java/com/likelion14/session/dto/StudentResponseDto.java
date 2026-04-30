package com.likelion14.session.dto;

import com.likelion14.session.entity.Student;
import lombok.Getter;

@Getter
public class StudentResponseDto {
    private String name;
    private String studentNumber;
    private Integer age;
    private String major;

    //매핑을 위해 추가
    private String bio;
    private String phoneNum;

    public StudentResponseDto(Student student) {
        this.name = student.getName();
        this.studentNumber = student.getStudentNumber();
        this.age = student.getAge();
        this.major = student.getMajor();

        //매핑을 위해 추가
        this.bio = student.getProfile().getBio();
        this.phoneNum = student.getProfile().getPhoneNum();
    }
}

