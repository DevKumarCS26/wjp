package com.sms.service;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

import com.sms.entities.Student;
import com.sms.enums.Course;
import com.sms.exceptions.CustomException;
import com.sms.validation.Validator;

public class StudentService {
	private HashMap<Integer, Student> map = new HashMap<>();
	private Validator v = new Validator(map);
	Scanner sc = new Scanner(System.in);
	
	public void addNewStudent(Student s) throws CustomException{
		v.validateEmail(s.getEmail());
		v.validateMarks(s);
		v.validateRollNum(s);
		v.validateSeatCap(s);
		
		map.put(s.getRollNumber(), s);
	}
	
	public void cancelAdmission(int rollNum) throws CustomException{
		v.findStudent(rollNum);
		
		map.remove(rollNum);
	}
	
	public void listAllStudents() {
		map.values().stream().forEach(System.out::println);;
	}
	
	public void listStudentByCourse(Course c) {
		List<Student> s = map.values().stream().filter(st -> st.getCourse() == c).toList();
		System.out.println(s);
	}
	
	public void searchStudent(int id) throws CustomException{
		v.findStudent(id);
		System.out.println(map.get(id));
	}
	
	public void updateMarks(int id) throws CustomException{
		System.out.print("Enter updated marks: ");
		map.get(id).setMarks(sc.nextInt());
	}
	
	public void deleteStudentByCourse(Course c) {
		map.values().removeIf(st -> st.getCourse() == c);
	}
	
	public void listStudentsSortedByRoll() {
		map.values()
		.stream()
		.sorted(Comparator.comparingInt(st -> st.getRollNumber()))
		.forEach(System.out::println);
	}
	
	public void listStudentsSortedByMarks() {
		map.values()
		.stream()
		.sorted(Comparator
		.comparingInt(st -> st.getMarks()))
		.forEach(System.out::println);
	}
	
}
