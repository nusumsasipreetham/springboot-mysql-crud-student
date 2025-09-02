package com.example.ApplicationManagementSystem.controller;

import com.example.ApplicationManagementSystem.entity.Applicant;
import com.example.ApplicationManagementSystem.service.ApplicantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applicants")
public class ApplicationController {

    @Autowired
    private ApplicantService applicantService;

    @GetMapping
    public List<Applicant> getAllApplicants(){
        return applicantService.getAllApplicants();
    }

    @GetMapping("/getBYStatus")
    public List<Applicant> getApplicantBystatus(@RequestParam String  status){
        return applicantService.getApplicantBYStatus(status);
    }

    @GetMapping("/getBYName")
    public List<Applicant> getApplicantByPartialName(@RequestParam String  name){
        return applicantService.getApplicantBYPartialName(name);
    }

    @PostMapping
    public Applicant saveApplicant(@RequestBody Applicant applicant){
        return applicantService.saveApplicantCrud(applicant);
    }

    @GetMapping("/pages")
    public Iterable<Applicant> getApplicantWithPagination(@RequestParam int page,
                                                          @RequestParam int size){
        return applicantService.getApplicantsWithPagination(page,size);

    }
}
