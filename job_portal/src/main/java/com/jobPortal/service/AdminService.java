package com.jobPortal.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jobPortal.DTO.AdminDTO;
import com.jobPortal.Enum.Role;
import com.jobPortal.entity.Admin;
import com.jobPortal.repository.AdminRepository;

@Service
public class AdminService {
	
	@Autowired
	private AdminRepository adminRepository;
	
	public List<AdminDTO>getAllUsers(){
		return adminRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
	}

	
	public AdminDTO blockUser(Long id) {
		Admin user = adminRepository.findById(id).orElse(null);
		if(user != null) {
			user.setBlocked(true);
			adminRepository.save(user);
			return toDTO(user);
		}
		return null;
		
	}
	public AdminDTO unBlockUser(Long id) {
		Admin user = adminRepository.findById(id).orElse(null);
		if(user != null) {
			user.setBlocked(false);
		adminRepository.save(user);
		return toDTO(user);
		}
		return null;
	}
	
	public List<AdminDTO>getUserByRole(Role role){
		return adminRepository.findByRole(role).stream().map(this::toDTO).collect(Collectors.toList());
	}
	
	public AdminDTO upadateStatus(Long id,boolean isActive) {
		Admin user = adminRepository.findById(id).orElse(null);
		if (user==null)throw new RuntimeException("User not found"); 	
		user.setActive(isActive);
		adminRepository.save(user);
		return toDTO(user);
	}
	
	private AdminDTO toDTO(Admin admin) {
		return new AdminDTO(
				admin.getId(),
				admin.getName(),
				admin.getEmail(),
				admin.getRole(),
				admin.isActive(),
				admin.isBlocked());
	}
}
