package com.durga;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.durga.entities.Student;
import com.durga.services.StudentService;
import com.durga.services.StudentServiceImp;

@SpringBootApplication
public class SpringBoot1Application 
{

	public static void main(String[] args)
	{
		ApplicationContext context =  SpringApplication.run(SpringBoot1Application.class, args);
		
		StudentService stdService =  context.getBean(StudentServiceImp.class);
		
		//Insert Operation...........
//		Student std = new Student();
//		
//		std.setName("Shankar");
//		std.setRollno(102);
//		
//		boolean status = stdService.addStudentDetails(std);
//		
//		if(status)
//		{
//			System.out.println("Student Details Inserted........");
//		}
//		
//		else 
//		{
//		    System.out.println("Student Details Not Inserted...........");	
//		}
		
		//Select Operation...............
		
//		List<Student> stdList = stdService.getAllStdDetails();
//		for(Student std : stdList)
//		{
//			
//			System.out.println("ID is " + std.getId());
//			System.out.println("name is: " + std.getName());
//			System.out.println("Roll No." + std.getRollno());
//			
//			System.out.println("---------------------------------");
//		}
		
		//Select Operation 2-----------------
		
//		Student std = stdService.getStdDerails(3L);
//		
//		if(std != null)
//		{
//			System.out.println("ID is " + std.getId());
//			System.out.println("name is: " + std.getName());
//			System.out.println("Roll No." + std.getRollno());
//			
//			System.out.println("---------------------------------");
//		}
//		
//		else
//		{
//			System.out.println("Student ID is Not Found........................");
//		}
		
		//Update Operation......................
		
		 boolean status = stdService.updateStdDetails(1L, "Mohanty");
		 
		 if(status)
		 {
			 System.out.println("Student Details Update Successfully............");
		 }
		 
		 else
		 {
			 System.out.println("Student Details not Update Successfull............... ");
		 }
		
	}

}
