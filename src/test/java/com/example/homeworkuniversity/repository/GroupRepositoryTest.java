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
public class GroupRepositoryTest {
    @Autowired
    private GroupRepository groupRepository;
    @Autowired
    private StudentRepository studentRepository;

    private final Integer number = 10;
    private final Integer number2 = 20;
    private final String surname = "Поспелов";
    // POST
    @Test
    public void GroupRepository_SaveAll_ReturnSavedGroup(){
        Group group = Group.builder().number(number).build();

        Group savedGroup = groupRepository.save(group);

        assertThat(savedGroup).isNotNull();
        assertThat(savedGroup.getId()).isGreaterThan(0);
    }
    // GET
    @Test
    public void GroupRepository_GetAll_ReturnsMoreThanOneGroups(){
        Group group1 = Group.builder().number(number).build();
        Group group2 = Group.builder().number(number2).build();

        groupRepository.save(group1);
        groupRepository.save(group2);

        List<Group> foundGroup = groupRepository.findAll();

        assertThat(foundGroup).isNotNull();
        assertThat(foundGroup.size()).isEqualTo(2);
    }
    @Test
    public void GroupRepository_FindById_ReturnsMoreThanOneGroups(){
        Group group = Group.builder().number(number).build();

        Group savedGroup = groupRepository.save(group);

        Group foundGroup = groupRepository.findById(savedGroup.getId())
                .orElseThrow(() -> new RuntimeException("Group not found with id: " + group.getId()));

        assertThat(foundGroup).isNotNull();
    }
    // UPDATE
    @Test
    public void GroupRepository_UpdateGroup_ReturnGroupNotNull(){
        Group group = Group.builder().number(number).build();

        Group savedGroup = groupRepository.save(group);

        Student student = Student.builder().surname(surname).studentGroup(savedGroup).build();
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
    public void GroupRepository_DeleteGroupById_ReturnPokemonNotNull(){
        Group group = Group.builder()
                .number(1)
                .build();
        Group savedGroup = groupRepository.save(group);

        
        groupRepository.deleteById(savedGroup.getId());
        Optional<Group> returnGroup = groupRepository.findById(savedGroup.getId());

        assertThat(returnGroup).isEmpty();
    }
}
