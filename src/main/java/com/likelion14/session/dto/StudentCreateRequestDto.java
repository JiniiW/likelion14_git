package com.likelion14.session.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class StudentCreateRequestDto {
    private String name;
    private String studentNumber;
    private Integer age;
    private String major;

    //매핑을 위해 추가
    private String bio;
    private String phoneNum;
}