package com.durga.services;

import java.util.List;

import com.durga.entities.Student;

public interface StudentService  {
	
	public boolean addStudentDetails(Student std);
	public List<Student> getAllStdDetails();
	public Student getStdDetails(long id);
	
	public boolean updateStdDetails(long id, String name);
	

}
