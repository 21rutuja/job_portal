package com.jobPortal.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobPortal.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long>{

	Student save(Student student);

	Optional<Student> findByEmail(String email);

	

	

}
