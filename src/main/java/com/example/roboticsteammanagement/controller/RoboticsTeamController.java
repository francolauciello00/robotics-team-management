
package com.example.roboticsteammanagement.controller;

import com.example.roboticsteammanagement.model.RoboticsTeam;
import com.example.roboticsteammanagement.repository.RoboticsTeamRepository;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/teams")
public class RoboticsTeamController {

    private final RoboticsTeamRepository repository;

    public RoboticsTeamController(RoboticsTeamRepository repository) {
        this.repository = repository;
    }

    // GET - Retrieve all robotics teams
    @GetMapping
    public List<RoboticsTeam> getTeams() {
        return repository.findAll();
    }

    // POST - Create a new robotics team
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RoboticsTeam createTeam(@RequestBody RoboticsTeam team) {
        return repository.save(team);
    }

    // DELETE - Remove a robotics team
    @DeleteMapping("/{teamName}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTeam(@PathVariable String teamName) {
        repository.deleteById(teamName);
    }

    // PUT - Update an existing robotics team
    @PutMapping("/{teamName}")
    public RoboticsTeam updateTeam(
            @PathVariable String teamName,
            @RequestBody RoboticsTeam updatedTeam) {

        RoboticsTeam existingTeam = repository.findById(teamName)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Team not found"));

        existingTeam.setTeamNumber(updatedTeam.getTeamNumber());
        existingTeam.setNumStudents(updatedTeam.getNumStudents());

        return repository.save(existingTeam);
    }
}



