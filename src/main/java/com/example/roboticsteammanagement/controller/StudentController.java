
package com.example.roboticsteammanagement.controller;

import com.example.roboticsteammanagement.model.Student;
import com.example.roboticsteammanagement.model.RoboticsTeam;
import com.example.roboticsteammanagement.repository.StudentRepository;
import com.example.roboticsteammanagement.repository.RoboticsTeamRepository;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository repository;
    private final RoboticsTeamRepository teamRepository;

    public StudentController(
            StudentRepository repository,
            RoboticsTeamRepository teamRepository) {
        this.repository = repository;
        this.teamRepository = teamRepository;
    }

    // GET - Retrieve all students
    @GetMapping
    public List<Student> getStudents() {
        return repository.findAll();
    }

    // GET - Retrieve one student
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found"));
    }

    // POST - Create a student
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student createStudent(@RequestBody Student student) {
        return repository.save(student);
    }

    // PUT - Update a student
    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable Long id,
            @RequestBody Student updatedStudent) {

        Student existingStudent = getStudent(id);

        existingStudent.setFirstName(updatedStudent.getFirstName());
        existingStudent.setLastName(updatedStudent.getLastName());
        existingStudent.setGradeLevel(updatedStudent.getGradeLevel());

        return repository.save(existingStudent);
    }

    // DELETE - Remove a student
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(@PathVariable Long id) {
        Student student = getStudent(id);
        repository.delete(student);
    }


    // POST - Assign a student to a robotics team
    @PostMapping("/{studentId}/team/{teamName}")
    public Student assignStudentToTeam(
            @PathVariable Long studentId,
            @PathVariable String teamName) {

        Student student = getStudent(studentId);

        RoboticsTeam team = teamRepository.findById(teamName)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Team not found"));

        // Student is already assigned to this team
        if (student.getTeam() != null &&
                student.getTeam().getTeamName().equals(teamName)) {
            return student;
        }

        // Count actual students assigned to the team
        long currentMembers = repository.countByTeam_TeamName(teamName);

        // Reject assignment if team is full
        if (currentMembers >= 10) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Team is full");
        }

        // Assign student and save to PostgreSQL
        student.setTeam(team);

        return repository.save(student);
    }

}


