package com.example.ApplicationManagementSystem.repository;

import com.example.ApplicationManagementSystem.entity.Applicant;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface ApplicationPagingAndSortingRepository  extends PagingAndSortingRepository<Applicant,Long> {


}
