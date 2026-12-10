
package com.example.roboticsteammanagement.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class RoboticsTeam {

    @Id
    private String teamName;

    private String teamNumber;
    private int numStudents;

    // Required by JPA
    protected RoboticsTeam() {
    }

    // Constructor
    public RoboticsTeam(String teamName, String teamNumber, int numStudents) {
        this.setTeamName(teamName);
        this.setTeamNumber(teamNumber);
        this.setNumStudents(numStudents);
    }

    // Getters
    public String getTeamName() {
        return teamName;
    }

    public String getTeamNumber() {
        return teamNumber;
    }

    public int getNumStudents() {
        return numStudents;
    }

    // Setters
    public void setNumStudents(int numStudents) {
        if (numStudents >= 0 && numStudents <= 10) {
            this.numStudents = numStudents;
        } else {
            throw new IllegalArgumentException(
                    "Number of students must be between 0 and 10"
            );
        }
    }

    public void setTeamNumber(String teamNumber) {
        if (teamNumber != null && !teamNumber.isBlank()) {
            this.teamNumber = teamNumber;
        } else {
            throw new IllegalArgumentException(
                    "Team number cannot be empty"
            );
        }
    }

    public void setTeamName(String teamName) {
        if (teamName != null && !teamName.isBlank()) {
            this.teamName = teamName;
        } else {
            throw new IllegalArgumentException(
                    "Team name cannot be null or blank"
            );
        }
    }

    // Student management
    public void addStudent() {
        setNumStudents(this.numStudents + 1);
    }

    public void removeStudent() {
        setNumStudents(this.numStudents - 1);
    }
}
