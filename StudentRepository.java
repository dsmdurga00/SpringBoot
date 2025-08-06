package com.durga.repositpry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.durga.entities.Student;

public interface StudentRepository extends JpaRepository<Student, Long>{
	
	

}
