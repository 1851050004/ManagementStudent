package com.anh.ManagementStudent.student;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;


public class StudentServiceTest {

    @InjectMocks
    private StudentService studentService;

    @Mock
    private StudentMapper studentMapper;

    @Mock
    private StudentRepository studentRepository;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }


    @Test
    public void should_successfully_save_student() {
        //Given
        StudentDto dto = new StudentDto(
            "Anh", 
            "AN", 
            "anh@mail", 
            1
        );
        Student student = new Student(
            "Anh", 
            "AN", 
            "anh@mail", 
            24
        );
        Student saveStudent = new Student(
            "Anh", 
            "AN", 
            "anh@mail", 
            24
        );
        saveStudent.setId(1);
        //Mock the calls
        when(studentMapper.toStudent(dto))
            .thenReturn(student);
        when(studentRepository.save(student))
            .thenReturn(saveStudent);
        when(studentMapper.toStudentReponseDto(saveStudent))
            .thenReturn(new StudentResponseDto(
                "Anh", 
                "AN", 
                "anh@mail"
            ));
        //When
        StudentResponseDto responseDto = studentService.saveStudent(dto);
        //Then
        assertEquals(dto.firstname(), responseDto.firstname());
        assertEquals(dto.lastname(), responseDto.lastname());
        assertEquals(dto.email(), responseDto.email());
    }


    @Test
    public void should_return_all_students() {
        //Given
        List<Student> students = new ArrayList<>();
        students.add(new Student(
            "Ha", 
            "bao", 
            "ha@mail", 
            25));
        //Mock the call
        when(studentRepository.findAll())
            .thenReturn(students);
        when(studentMapper.toStudentReponseDto(any(Student.class)))
            .thenReturn(new StudentResponseDto(
            "Ha", 
            "bao", 
            "ha@mail"
        ));
        //When
        List<StudentResponseDto> responseDtos = studentService.findAllStudents();
        //Then
        assertEquals(students.size(), responseDtos.size());
        verify(studentRepository,times(1)).findAll();
    }

    @Test
    public void should_return_student_by_id() {
        //Given
        Integer studentId = 1;
        Student student = new Student(
            "Ha", 
            "bao", 
            "ha@mail",
            20
            );    
        //Mock the calls
        when(studentRepository.findById(studentId))
            .thenReturn(Optional.of(student));
        when(studentMapper.toStudentReponseDto(any(Student.class)))
            .thenReturn(new StudentResponseDto(
            "Ha", 
            "bao", 
            "ha@mail"
        ));   
        //When
        StudentResponseDto responseDto = studentService.findStudentById(studentId);
        //Then
        assertEquals(responseDto.firstname(), student.getFirstname());
        assertEquals(responseDto.lastname(), student.getLastname());
        assertEquals(responseDto.email(), student.getEmail());

        verify(studentRepository, times(1)).findById(studentId);
    }

    @Test
    public void should_return_student_by_name() {
        //Given
        String name = "Anh";
        List<Student> students = new ArrayList<>();
        students.add(new Student(
            "Anh", 
            "Duy", 
            "duy@mail", 
            12
        ));
        //mOCK THE CALLS
        when(studentRepository.findAllByFirstnameContaining(name))
            .thenReturn(students);
        when(studentMapper.toStudentReponseDto(any(Student.class)))
            .thenReturn(new StudentResponseDto(
            "Anh", 
            "Duy", 
            "duy@mail"
        ));
        //When
        List<StudentResponseDto> responseDto = studentService.findAllByName(name);
        //Then
        assertEquals(students.size(), responseDto.size());
        verify(studentRepository, times(1)).findAllByFirstnameContaining(name);
    }
}
