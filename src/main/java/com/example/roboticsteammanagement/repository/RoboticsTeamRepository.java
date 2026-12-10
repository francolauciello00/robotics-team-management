package com.example.roboticsteammanagement.repository;

import com.example.roboticsteammanagement.model.RoboticsTeam;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoboticsTeamRepository
        extends JpaRepository<RoboticsTeam, String> {
}