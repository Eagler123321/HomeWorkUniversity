
package com.example.homeworkuniversity.service.student;

import com.example.homeworkuniversity.dto.StudentDto;
import com.example.homeworkuniversity.entity.Student;
import com.example.homeworkuniversity.error.BadWordException;
import com.example.homeworkuniversity.mapper.StudentMapper;
import com.example.homeworkuniversity.repository.GroupRepository;
import com.example.homeworkuniversity.repository.StudentRepository;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
@Slf4j
public class StudentServiceImpl implements StudentService {
    private static final Logger logger
            = LoggerFactory.getLogger(StudentServiceImpl.class);

    private final StudentRepository studentRepository;
    private final GroupRepository groupRepository;
    private final StudentMapper studentMapper;

    public StudentServiceImpl(StudentRepository studentRepository, GroupRepository groupRepository, StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.groupRepository = groupRepository;
        this.studentMapper = studentMapper;
    }

    @Override
    public StudentDto createStudent(StudentDto studentDto){

        logger.debug("Create student with data {} {}", studentDto, studentDto.getSurname());

        validateStudentData(studentDto);

        Student newStudent = studentMapper.toEntity(studentDto);

        newStudent.setStudentGroup(groupRepository.getReferenceById(studentDto.getStudentGroupId()));

        return studentMapper.toDto(studentRepository.save(newStudent));
    }

    @Override
    public StudentDto updateStudentById(StudentDto studentDto, Long id) {
        logger.debug("Update student by id {}", id);

        validateStudentData(studentDto);

        Student newStudent = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        newStudent.setSurname(studentDto.getSurname());

        newStudent.setStudentGroup(groupRepository.getReferenceById(studentDto.getStudentGroupId()));

        return studentMapper.toDto(studentRepository.save(newStudent));

    }

    @Override
    public void deleteStudentById(Long id) {
        logger.debug("Delete student by id {}", id);
        studentRepository.deleteById(id);
    }
    @Override
    public List<StudentDto> getStudents() {
        logger.debug("Get all students");
        List<Student> allStudents = studentRepository.findAll();

        return allStudents.stream()
                .map(studentMapper :: toDto)
                .collect(toList());
    }

    @Override
    public StudentDto getStudentById(Long id) {
        logger.debug("Get student by id {}", id);
        return studentMapper.toDto(studentRepository.getReferenceById(id));
    }

    private void validateStudentData(StudentDto studentDto) {
        List<String> badWords = List.of("долбоёб", "мудак", "придурок");
        String surname = studentDto.getSurname().toLowerCase();

        boolean containsForbiddenWord = badWords.stream()
                .anyMatch(surname::contains);

        if (containsForbiddenWord) {
            throw new BadWordException();
        }
    }
}
