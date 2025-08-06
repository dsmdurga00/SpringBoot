package com.durga.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.durga.SpringBoot1Application;
import com.durga.entities.Student;
import com.durga.repositpry.StudentRepository;

@Service
public class StudentServiceImp implements StudentService {

    private final SpringBoot1Application springBoot1Application;

	@Autowired
	private StudentRepository studentRepository;

    StudentServiceImp(SpringBoot1Application springBoot1Application) {
        this.springBoot1Application = springBoot1Application;
    }
	
	@Override
	public boolean addStudentDetails(Student std)
	{
		
		boolean status = false;
		
		try {
		studentRepository.save(std);
		
		status = true;
		
		}
		catch(Exception e)
		{
		
			e.printStackTrace();
			status =  false;
		}
		
		return status;
		
		
	}

	@Override
	public List<Student> getAllStdDetails() {
		
		return studentRepository.findAll();
	}

	@Override
	public Student getStdDetails(long id) {
		Optional<Student> optional =  studentRepository.findById(id);
		
		if(optional.isPresent())
		{
			return optional.get();
		}
		else {
		
		return null;
		}
	}

	
	@Override
	public boolean updateStdDetails(long id, String name) {
		
		Student std = 	getStdDetails(id);
		
		if(std != null) {
			
			std.setName(name);
			studentRepository.save(std);
			
                  return true;
		}
		
		return false;
	}

}
