package com.example.studentmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.studentmanagement.entity.Admission;
import com.example.studentmanagement.repository.AdmissionRepository;

@Service
	public class AdmissionService {
	    @Autowired
	    private AdmissionRepository repository;

	    public void verifyDocument(Long id) {
	        Admission admission = repository.findById(id).orElseThrow();
	        admission.setStatus("VERIFIED");
	        repository.save(admission);
	    }

	    public List<Admission> getMeritList() {
	        return repository.findAllByOrderByEntranceScoreDesc();
	    }
	}

