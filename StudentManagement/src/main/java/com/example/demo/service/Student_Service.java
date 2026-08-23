package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Student;
import com.example.demo.repo.StudentRepo;

@Service
public class Student_Service {
	
    @Autowired
	private StudentRepo st_repo;
    
    public Student login(String email, String password) {

        return st_repo
                .findByEmail(email)
                .filter(student ->
                        student.getPassword().equals(password))
                .orElse(null);
    }
    
	public Student insert(Student s) {
		return st_repo.save(s);
	}
	
	public List<Student> getall(){
		return st_repo.findAll();
	}
	
	public Student getbyID(int id) {
		return st_repo.findById(id).orElse(null);
		
	}
	public Student update(int id, Student student  ) {
		Student existStud= st_repo.findById(id).orElse(null);
		
		if(existStud!=null) {
			existStud.setSname(student.getSname());
			existStud.setCourse(student.getCourse());
			existStud.setEmail(student.getEmail());
			
			return st_repo.save(existStud);
		}
		return null;
	}
	
	public void delete(int id) {
		st_repo.deleteById(id);
	}
	
}
