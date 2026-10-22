package com.example.roboticsteammanagement.model;

public class RoboticsTeam {

    private String teamName;
    private String teamNumber;
    private int numStudents;


    public RoboticsTeam(String teamName, String teamNumber, int numStudents) {


        this.setTeamName(teamName);
        this.setTeamNumber(teamNumber);
        this.setNumStudents(numStudents);

    }

    public String getTeamName() {
        return teamName;
    }
    public String getTeamNumber() {
        return teamNumber;
    }
    public int getNumStudents() {
        return numStudents;
    }
    public void setNumStudents(int numStudents) {
        if (numStudents >= 0&&numStudents <= 10) {
            this.numStudents = numStudents;
        }else  {
            throw new IllegalArgumentException("Number of students cannot be negative");
        }
    }
    public void setTeamNumber(String teamNumber){
        if (teamNumber != null && !teamNumber.isBlank()) {
            this.teamNumber = teamNumber;
        }else  {
            throw new IllegalArgumentException("Team number cannot be empty");
        }
    }
    public void setTeamName(String teamName) {
    if(teamName != null && !teamName.isBlank()) {
        this.teamName = teamName;
    }else   {
        throw new IllegalArgumentException("Team name cannot be null or blank");
        }
    }
    public void addStudent() {
        setNumStudents(this.numStudents + 1);
    }
    public void removeStudent() {
        setNumStudents(this.numStudents - 1);
    }

}
