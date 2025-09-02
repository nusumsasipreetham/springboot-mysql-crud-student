package com.example.ApplicationManagementSystem.repository;

import com.example.ApplicationManagementSystem.entity.Applicant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ApplicantJpaRepository extends JpaRepository<Applicant,Long> {
    List<Applicant> findBYStatus(String status);

    @Query("select a from applicant a where a.name Like %:name%")
    List<Applicant> findApplicantsByPartialName(@Param("name") String name);
}

