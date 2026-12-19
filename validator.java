package com.sms.validation;

import java.util.HashMap;
import java.util.Map;

import com.sms.entities.Student;
import com.sms.exceptions.CustomException;

public class Validator{
	
	Map<Integer, Student> map;
	
	public Validator(Map<Integer, Student> map){
		this.map = map;
	}
	
	public void validateEmail(String email) throws CustomException{
		if( email == null || 
     	   !email.contains("@") || 
		   !email.contains(".com") || 
		   	map.values().
		   	stream().
		   	anyMatch(s -> s.getEmail().equalsIgnoreCase(email))) 
		{
			
			throw new CustomException("Email check: fail, invalid email/Duplicate");
		}
		System.out.println("Email check: pass");
	}
	
	public void validateRollNum(Student s) throws CustomException{
		if(map.containsKey(s.getRollNumber())) {
			throw new CustomException("Id check: fail, Id already exists!");
		}
		System.out.println("ID check: pass!");
	}
	
	public void validateMarks(Student s) throws CustomException{
		if(!(s.getMarks() >= s.getCourse().getMinMarks())) {
			throw new CustomException("Mark check: fail, insufficient marks!");
		}
		System.out.println("Mark check: pass");
	}
	
	public void validateSeatCap(Student s) throws CustomException{
		long vacancy = map.values().stream().filter(st -> st.getCourse() == s.getCourse()).count();
		
		if(!(vacancy < s.getCourse().getMaxCap())) {
			throw new CustomException("Seat check: fail, no seats available");
		}
		System.out.println("Seat check: pass");
	}
	
	public void findStudent(int id) throws CustomException {
		if(!(map.containsKey(id))) throw new CustomException("Student dosen't exists!");
	}
	
}


