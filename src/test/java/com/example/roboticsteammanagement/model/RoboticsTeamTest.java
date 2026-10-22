package com.example.roboticsteammanagement.model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class RoboticsTeamTest {
    @Test
    public void shouldCreateRoboticsTeam() {
        RoboticsTeam team1 = new RoboticsTeam("SDMCyberPanthers","15005X",10);

        assertEquals("SDMCyberPanthers",team1.getTeamName());
        assertEquals("15005X",team1.getTeamNumber());
        assertEquals(10,team1.getNumStudents());
    }

    @Test
    void shouldRejectNegativeStudents() {
        assertThrows(IllegalArgumentException.class, () -> {
            new RoboticsTeam("Panthers", "15005X", -5);});
    }

    @Test
    void shouldAllowZeroStudents() {
        RoboticsTeam team1 = new RoboticsTeam("SDMCyberPanthers","15005X",0);
        assertEquals("SDMCyberPanthers",team1.getTeamName());
        assertEquals("15005X",team1.getTeamNumber());
        assertEquals(0,team1.getNumStudents());
    }

    @Test
    void testSetNumStudents() {
    RoboticsTeam team1 = new RoboticsTeam("SDMCyberPanthers","15005X",10);
    team1.setNumStudents(5);
        assertEquals(5,team1.getNumStudents());
    }
    @Test
    void shouldRejectNegativeStudentsInSetter() {
    RoboticsTeam team1 = new RoboticsTeam("SDMCyberPanthers","15005X",5);
    assertThrows(IllegalArgumentException.class, () -> {team1.setNumStudents(-5);});
    assertEquals(5, team1.getNumStudents());
    }

    @Test
    void shouldRejectEmptyTeamNumber() {
    RoboticsTeam team1 = new RoboticsTeam("DMCyberPanthers","15005X",5);
    assertThrows(IllegalArgumentException.class, () -> {team1.setTeamNumber("");});
    assertEquals("15005X",team1.getTeamNumber());
    }

    @Test
    void shouldRejectNullTeamNumber() {
    RoboticsTeam team1 = new RoboticsTeam("SDMCyberPanthers","15005X",5);
    assertThrows(IllegalArgumentException.class, () -> {team1.setTeamNumber(null);});
    assertEquals("15005X",team1.getTeamNumber());
    }

    @Test
    void shouldRejectEmptyTeamName() {
        RoboticsTeam team1 = new RoboticsTeam("SDMCyberPanthers","15005X",5);
        assertThrows(IllegalArgumentException.class, () -> {team1.setTeamName("");});
        assertEquals("SDMCyberPanthers",team1.getTeamName());
    }
    @Test
    void shouldRejectNullTeamName() {
        RoboticsTeam team1 = new RoboticsTeam("SDMCyberPanthers","15005X",5);
        assertThrows(IllegalArgumentException.class, () -> {team1.setTeamName(null);});
        assertEquals("SDMCyberPanthers",team1.getTeamName());
    }

    @Test
    void shouldRejectBlankTeamName() {
    RoboticsTeam team1 = new RoboticsTeam("SDMCyberPanthers","15005X",5);
    assertThrows(IllegalArgumentException.class, () -> {team1.setTeamName("   ");});
    assertEquals("SDMCyberPanthers",team1.getTeamName());
    }
    @Test
    void shouldAddOneStudent() {
        RoboticsTeam team1 = new RoboticsTeam("SDMCyberPanthers","15005X",5);
        team1.addStudent();
        assertEquals(6,team1.getNumStudents());
    }
    @Test
    void shouldRemoveOneStudent() {
        RoboticsTeam team1 = new RoboticsTeam("SDMCyberPanthers","15005X",5);
        team1.removeStudent();
        assertEquals(4,team1.getNumStudents());
    }
    @Test
    void shouldRejectRemovingStudentFromEmptyTeam() {
        RoboticsTeam team1 = new RoboticsTeam("SDMCyberPanthers","15005X",0);
        assertThrows(IllegalArgumentException.class, team1::removeStudent);
        assertEquals(0, team1.getNumStudents());
    }
    @Test
    void shouldRejectAddingStudentWhenTeamIsFull() {
        RoboticsTeam team1 = new RoboticsTeam("SDMCyberPanthers","15005X",10);
        assertThrows(IllegalArgumentException.class, team1::addStudent);
        assertEquals(10,team1.getNumStudents());
    }
}
