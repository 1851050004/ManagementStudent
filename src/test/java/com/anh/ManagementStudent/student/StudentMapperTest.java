package com.anh.ManagementStudent.student;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StudentMapperTest {
    
    private StudentMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new StudentMapper();
    }


    @Test
    public void shouldMapStudentDtoToStudent() {
        //Given
        StudentDto dto = new StudentDto(
            "Anh", 
            "Duy", 
            "duyanh@mail", 
            1);
        //When
        Student student = mapper.toStudent(dto);
        //Then
        assertEquals(dto.firstname(), student.getFirstname());
        assertEquals(dto.lastname(), student.getLastname());
        assertEquals(dto.email(), student.getEmail());
        assertNotNull(student.getSchool());
        assertEquals(dto.schoolId(), student.getSchool().getId());
    }

    @Test
    public void should_throw_null_pointer_exception_when_studentDto_is_null() {
        var exp = assertThrows(NullPointerException.class, () -> mapper.toStudent(null));
        assertEquals("The student Dto should not be null", exp.getMessage());
    }


    @Test
    public void shouldMapStudentResponseDtoToStudent() {
        // Given
        Student student = new Student( 
            "Duy", 
            "Anh", 
            "de@mail", 
            25);
        // when
        StudentResponseDto response = mapper.toStudentReponseDto(student);  
        // then
        assertEquals(response.firstname(), student.getFirstname());
        assertEquals(response.lastname(), student.getLastname());
        assertEquals(response.email(), student.getEmail());
    }
}
        
