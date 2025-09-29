package com.jobPortal.DTO;

public class StudentDTO {

	public long id;

	public  String name;
	public  String phone;
	public  String email;
	public String qualification;
	public  String resumeUrl;
	
	public StudentDTO(long id, String name, String phone, String email, String qualification, String resumeUrl) {
		super();
		this.id = id;
		this.name = name;
		this.phone = phone;
		this.email = email;
		this.qualification = qualification;
		this.resumeUrl = resumeUrl;
	}
	
	
	

}
