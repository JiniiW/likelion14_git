package com.likelion14.session.service;

import com.likelion14.session.dto.GradeRequestDto;
import com.likelion14.session.dto.GradeResponseDto;
import com.likelion14.session.entity.Grade;
import com.likelion14.session.entity.Student;
import com.likelion14.session.exception.StudentNotFoundException;
import com.likelion14.session.repository.GradeRepository;
import com.likelion14.session.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GradeService {
    private final StudentRepository studentRepository;
    private final GradeRepository gradeRepository;

    public void uploadStudentGrade(String studentNumber, List<GradeRequestDto> gradeRequestDtoList){

        // 학생정보 받아오기
        Student student = studentRepository.findByStudentNumber(studentNumber).orElseThrow(StudentNotFoundException::new);

        // 넣을 성적 정보 받아오기
        List<Grade> gradeList = gradeRequestDtoList.stream()
                .map(dto -> {
                    Grade grade = new Grade();
                    grade.setSubjectName(dto.getSubjectName());
                    grade.setGrade(dto.getGrade());
                    grade.setStudent(student);
                    return grade;
                }).toList();

        // 성적 정보를 모두 저장
        gradeRepository.saveAll(gradeList);
    }

    public List<GradeResponseDto> getStudentGrade(String studentNumber) {

        //학생정보 받아오기
        Student student = studentRepository.findByStudentNumber(studentNumber).orElseThrow(StudentNotFoundException::new);

        //학생에 해당하는 성적정보를 모두 가져오기
        List<Grade> gradeList = gradeRepository.findAllByStudent(student);

        //새로운 dto를 list화해서 받아오기
        return gradeList.stream().map(GradeResponseDto::new).toList();
    }
}
