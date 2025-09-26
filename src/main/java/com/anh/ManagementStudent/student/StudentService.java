package com.anh.ManagementStudent.student;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;



@Service
public class StudentService {
    private final StudentMapper mapper;
    private final StudentRepository repository;


    public StudentService(StudentMapper mapper, StudentRepository repository) {
        this.mapper = mapper;
        this.repository = repository;
    }

    public StudentResponseDto saveStudent(StudentDto dto) {
        var student = mapper.toStudent(dto);
        var saveStudent = repository.save(student);
        return mapper.toStudentReponseDto(saveStudent);
    }

    public List<StudentResponseDto> findAllStudents() {
        return repository.findAll()
                .stream()
                .map(mapper::toStudentReponseDto)
                .collect(Collectors.toList());
    }

    public StudentResponseDto findStudentById(Integer id) {
        return repository.findById(id)
                .map(mapper::toStudentReponseDto)
                .orElse(null);
    }
    
    public List<StudentResponseDto> findAllByName(String name) {
        return repository.findAllByFirstnameContaining(name)
                .stream()
                .map(mapper::toStudentReponseDto)
                .collect(Collectors.toList());
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
