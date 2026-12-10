
package com.example.roboticsteammanagement;

import com.example.roboticsteammanagement.controller.StudentController;
import com.example.roboticsteammanagement.model.RoboticsTeam;
import com.example.roboticsteammanagement.model.Student;
import com.example.roboticsteammanagement.repository.RoboticsTeamRepository;
import com.example.roboticsteammanagement.repository.StudentRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class StudentAssignmentTest {

    @Autowired
    private StudentController studentController;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RoboticsTeamRepository teamRepository;

    @Test
    void shouldRejectEleventhStudent() {

        // Create a unique test team
        String teamName = "TestTeam-" + UUID.randomUUID();

        RoboticsTeam team =
                new RoboticsTeam(teamName, "99999X", 0);

        teamRepository.save(team);

        // Create and assign 10 students
        for (int i = 1; i <= 10; i++) {

            Student student =
                    new Student("Student" + i, "Test", 7);

            student = studentRepository.save(student);

            studentController.assignStudentToTeam(
                    student.getId(), teamName);
        }

        // Verify the team has 10 assigned students
        assertEquals(
                10,
                studentRepository.countByTeam_TeamName(teamName)
        );

        // Create an 11th student
        Student extraStudent =
                new Student("Extra", "Student", 7);

        extraStudent = studentRepository.save(extraStudent);

        Long extraStudentId = extraStudent.getId();

        // Verify the 11th assignment is rejected
        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> studentController.assignStudentToTeam(
                        extraStudentId, teamName)
        );

        assertEquals(
                HttpStatus.CONFLICT,
                exception.getStatusCode()
        );

        // Confirm team still has exactly 10 students
        assertEquals(
                10,
                studentRepository.countByTeam_TeamName(teamName)
        );
    }
}
