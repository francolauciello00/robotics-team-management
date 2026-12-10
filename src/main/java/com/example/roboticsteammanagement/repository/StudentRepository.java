
package com.example.roboticsteammanagement.repository;

import com.example.roboticsteammanagement.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository
        extends JpaRepository<Student, Long> {

    long countByTeam_TeamName(String teamName);
}

