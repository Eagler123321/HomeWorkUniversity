package com.example.homeworkuniversity.repository;

import com.example.homeworkuniversity.entity.Group;
import com.example.homeworkuniversity.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.EmbeddedDatabaseConnection;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(connection = EmbeddedDatabaseConnection.H2)
public class StudentRepositoryTest {
    @Autowired
    private GroupRepository groupRepository;
    @Autowired
    private StudentRepository studentRepository;
    private final String surname = "Поспелов";
    private final String surname2 = "Кутепов";
    private final Long studentId = 1L;
    private final Integer number = 10;
    private final Integer number2 = 20;
    // POST
    @Test
    public void StudentRepository_SaveAll_ReturnSavedStudent(){
        Group group = Group.builder().number(number).build();
        Student student = Student.builder().surname(surname).studentGroup(group).build();

        Student savedStudent = studentRepository.save(student);

        assertThat(savedStudent).isNotNull();
        assertThat(savedStudent.getId()).isGreaterThan(0);
    }
    // GET
    @Test
    public void StudentRepository_GetAll_ReturnsMoreThanOneStudents(){
        Group group = Group.builder().number(number).build();
        Group group2 = Group.builder().number(number2).build();
        Student student = Student.builder().surname(surname).studentGroup(group).build();
        Student student2 = Student.builder().surname(surname2).studentGroup(group2).build();
        
        groupRepository.save(group);
        groupRepository.save(group2);
        studentRepository.save(student);
        studentRepository.save(student2);

        List<Student> students = studentRepository.findAll();

        assertThat(students).isNotNull();
        assertThat(students.size()).isEqualTo(2);
    }
    @Test
    public void StudentRepository_FindById_ReturnsMoreThanOneStudents(){
        Group group = Group.builder().number(1).build();
        Student student = Student.builder().surname(surname).studentGroup(group).build();

        Student savedStudent = studentRepository.save(student);

        Student foundGroup = studentRepository.findById(savedStudent.getId())
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + studentId));

        assertThat(foundGroup).isNotNull();
    }
    // UPDATE
    @Test
    public void StudentRepository_UpdateStudent_ReturnStudentNotNull(){
        Group group = Group.builder()
                .number(number)
                .build();
        Group savedGroup = groupRepository.save(group);

        Student student = Student.builder()
                .surname(surname)
                .studentGroup(savedGroup)
                .build();
        Student savedStudent = studentRepository.save(student);

        savedGroup.setNumber(number2);
        savedGroup.setStudentList(new ArrayList<>(List.of(savedStudent)));


        Group updatedGroup = groupRepository.save(savedGroup);

        assertThat(updatedGroup).isNotNull();
        assertThat(updatedGroup.getNumber()).isEqualTo(number2);
        assertThat(updatedGroup.getStudentList()).hasSize(1);
        assertThat(updatedGroup.getStudentList().get(0).getSurname()).isEqualTo(surname);
    }
    // DELETE
    @Test
    public void StudentRepository_DeleteStudentById_ReturnStudentNotNull(){
        Group group = Group.builder()
                .number(number)
                .build();
        Group savedGroup = groupRepository.save(group);


        groupRepository.deleteById(savedGroup.getId());
        Optional<Group> returnGroup = groupRepository.findById(savedGroup.getId());

        assertThat(returnGroup).isEmpty();
    }
}
