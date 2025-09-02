package com.example.ApplicationManagementSystem.service;

import com.example.ApplicationManagementSystem.entity.Applicant;
import com.example.ApplicationManagementSystem.repository.ApplicantCrudRepository;
import com.example.ApplicationManagementSystem.repository.ApplicantJpaRepository;
import com.example.ApplicationManagementSystem.repository.ApplicationPagingAndSortingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ApplicantService {

    @Autowired
    private ApplicantCrudRepository applicantCrudRepository;

    @Autowired
    private ApplicationPagingAndSortingRepository applicationPagingAndSortingRepository;

    @Autowired
    private ApplicantJpaRepository applicantJpaRepository;

    public List<Applicant> getAllApplicants(){
        Iterable<Applicant> all= applicantCrudRepository.findAll();
        List<Applicant> applicantList=new ArrayList<>();
        all.forEach(applicantList::add);
        return applicantList;
        // if we use a ListCrudRepository instead for CrudRepository
        //we directly return applicantCrudRepository.findAll();
    }

    public List<Applicant> getApplicantBYStatus(String status){
       return applicantJpaRepository.findBYStatus(status);
    }

    public List<Applicant> getApplicantBYPartialName(String name){
        return applicantJpaRepository.findApplicantsByPartialName(name);
    }

    public Applicant saveApplicantCrud(Applicant applicant){
        return applicantCrudRepository.save(applicant);
    }

    public Iterable<Applicant> getApplicantsWithPagination(int page,int size){
        return applicationPagingAndSortingRepository.findAll(PageRequest.of(page,size));
    }



}
