package com.example.ApplicationManagementSystem.repository;

import com.example.ApplicationManagementSystem.entity.Applicant;
import org.springframework.data.repository.CrudRepository;

public interface ApplicantCrudRepository extends CrudRepository<Applicant,Long> {
}
