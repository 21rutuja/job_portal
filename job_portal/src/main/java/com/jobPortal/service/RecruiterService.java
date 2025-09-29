package com.jobPortal.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jobPortal.DTO.RecruiterDTO;
import com.jobPortal.entity.Recruiter;
import com.jobPortal.repository.RecruiterRepository;

@Service
public class RecruiterService {

	@Autowired
	private RecruiterRepository recruiterRepository;

	public RecruiterDTO createRecruiter(RecruiterDTO dto) {
		Recruiter recruiter = new Recruiter(dto.id, dto.name, dto.email, dto.phone, dto.companyName,
				dto.companyDescription, dto.companyWebsite);

		recruiter = recruiterRepository.save(recruiter);
		return new RecruiterDTO(recruiter.getId(), recruiter.getName(), recruiter.getEmail(), recruiter.getPhone(),
				recruiter.getCompanyName(), recruiter.getCompanyDescription(), recruiter.getCompanywebsite());

	}

	public RecruiterDTO getRecruiterByEmail(String Email) {
		Recruiter recruiter = recruiterRepository.findByEmail(Email);
		if (recruiter == null)
			return null;

		return new RecruiterDTO(recruiter.getId(), recruiter.getName(), recruiter.getEmail(), recruiter.getPhone(),
				recruiter.getCompanyName(), recruiter.getCompanyDescription(), recruiter.getCompanywebsite()

		);

	}

	public RecruiterDTO getRecruiterById(Long id) {
		Optional<Recruiter> optionalRecruiter = recruiterRepository.findById(id);
		if (!optionalRecruiter.isPresent())
			return null;
		Recruiter recruiter = new Recruiter();
		return new RecruiterDTO(recruiter.getId(), recruiter.getName(), recruiter.getEmail(), recruiter.getPhone(),
				recruiter.getCompanyName(), recruiter.getCompanyDescription(), recruiter.getCompanywebsite());

	}

}
