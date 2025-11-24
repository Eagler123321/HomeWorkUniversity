package com.example.homeworkuniversity.service.student;

import com.example.homeworkuniversity.dto.StudentDto;
import com.example.homeworkuniversity.entity.Group;
import com.example.homeworkuniversity.entity.Student;
import com.example.homeworkuniversity.mapper.StudentMapper;
import com.example.homeworkuniversity.repository.GroupRepository;
import com.example.homeworkuniversity.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class StudentServiceImplTest {

    @InjectMocks
    private StudentServiceImpl studentServiceImpl;
    @Mock
    private StudentRepository studentRepository;
    @Mock
    private GroupRepository groupRepository;
    @Mock
    private StudentMapper studentMapper;

    private final String surname = "Поспелов";
    private final String surname2 = "Кутепов";
    private final Long studentId = 1L;
    private final Long studentId2 = 2L;
    private final Long groupId = 1L;
    private final Long groupId2 = 2L;
    private final Integer number = 10;
    private final Integer number2 = 20;

    @Test
    public void StudentService_CreateStudent_ReturnsStudentDto(){
        Group group = Group.builder().id(groupId).number(number).build();
        Student student = Student.builder()
                .surname(surname)
                .studentGroup(group)
                .build();
        StudentDto studentDto = StudentDto.builder()
                .surname(surname)
                .studentGroupId(groupId)
                .build();
        when(studentMapper.toEntity(studentDto)).thenReturn(student);
        when(studentRepository.save(any(Student.class))).thenReturn(student);
        when(groupRepository.getReferenceById(groupId)).thenReturn(group);
        when(studentMapper.toDto(student)).thenReturn(studentDto);

        StudentDto savedStudent = studentServiceImpl.createStudent(studentDto);

        assertThat(savedStudent).isNotNull();
        assertThat(savedStudent.getStudentGroupId()).isEqualTo(groupId);
        assertThat(savedStudent.getSurname()).isEqualTo(surname);
    }
    @Test
    public void StudentService_DeleteStudent_ReturnsStudentDto(){
        studentServiceImpl.deleteStudentById(studentId);

        verify(studentRepository).deleteById(studentId);
    }
    @Test
    public void StudentService_GetStudentById_ReturnsStudentDto() {
        Group group = Group.builder().id(groupId).number(number).build();
        Student student = Student.builder()
                .id(studentId)
                .surname(surname)
                .studentGroup(group)
                .build();
        StudentDto studentDto = StudentDto.builder()
                .surname(surname)
                .studentGroupId(group.getId())
                .build();

        when(studentRepository.getReferenceById(studentId)).thenReturn(student);
        when(studentMapper.toDto(any(Student.class))).thenReturn(studentDto);

        StudentDto savedStudent = studentServiceImpl.getStudentById(studentId);

        assertThat(savedStudent).isNotNull();
        assertThat(savedStudent.getSurname()).isEqualTo(surname);
    }
    @Test
    public void getStudents(){
        Group group = Group.builder().id(groupId).number(number).build();
        Group group2 = Group.builder().id(groupId2).number(number2).build();
        Student student1 = Student.builder()
                .id(studentId)
                .surname(surname)
                .studentGroup(group)
                .build();
        Student student2 = Student.builder()
                .id(studentId2)
                .surname(surname2)
                .studentGroup(group2)
                .build();
        List<Student> students = Arrays.asList(student1, student2);

        StudentDto studentDto1 = StudentDto.builder()
                .surname(surname)
                .studentGroupId(groupId2)
                .build();
        StudentDto studentDto2 = StudentDto.builder()
                .surname(surname2)
                .studentGroupId(groupId2)
                .build();

        when(studentRepository.findAll()).thenReturn(students);
        when(studentMapper.toDto(student1)).thenReturn(studentDto1);
        when(studentMapper.toDto(student2)).thenReturn(studentDto2);

        List<StudentDto> result = studentServiceImpl.getStudents();

        assertThat(result).isNotNull();
        assertThat(result).hasSize(2);
        assertThat(result).containsExactlyInAnyOrder(studentDto1, studentDto2);
    }
    @Test
    public void StudentService_UpdateStudent_ReturnsStudentDto(){
        Long studentId = 1L;
        Group group = Group.builder().id(groupId).number(number).build();
        Student student = Student.builder()
                .surname(surname)
                .studentGroup(group)
                .build();
        StudentDto studentDto = StudentDto.builder()
                .surname(surname)
                .studentGroupId(groupId)
                .build();

        when(studentRepository.findById(studentId)).thenReturn(Optional.of(student));
        when(studentRepository.save(Mockito.any(Student.class))).thenReturn(student);
        when(studentMapper.toDto(any(Student.class))).thenReturn(studentDto);

        StudentDto savedStudent = studentServiceImpl.updateStudentById(studentDto, studentId);

        assertThat(savedStudent).isNotNull();
    }
}
