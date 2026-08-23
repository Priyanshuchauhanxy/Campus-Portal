package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.stereotype.Controller;

import com.example.demo.model.Student;
import com.example.demo.repo.StudentRepo;
import com.example.demo.service.EventService;
import com.example.demo.service.Student_Service;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/student")
public class StudentController {

	@GetMapping("/")
	public String root() {
		return "redirect:/student/login";
	}

	@Autowired
	private Student_Service st_service;

	@Autowired
	private EventService eventService;

	@GetMapping("/register")
	public String showRegisterPage(Model model) {
		model.addAttribute("student", new Student());
		return "register";
	}

	@PostMapping("/register")
	public String insert(@ModelAttribute Student student) {
		st_service.insert(student);
		return "redirect:/student/login";
	}

	@GetMapping("/login")
	public String showLoginPage() {
		return "login";
	}

	@PostMapping("/login")
	public String login(
			@RequestParam String email,
			@RequestParam String password,
			HttpSession session) {

		Student student = st_service.login(email, password);

		if (student != null) {
			session.setAttribute("student", student);
			return "redirect:/student/dashboard";
		}
		return "redirect:/student/login?error=true";
	}

	@GetMapping("/dashboard")
	public String dashboard(HttpSession session, Model model) {
		Student student = (Student) session.getAttribute("student");

		if (student == null) {
			return "redirect:/student/login";
		}
		model.addAttribute("student", student);
		model.addAttribute("events", eventService.getUpcomingEvents());
		return "dashboard";

	}

	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/student/login";
	}
	// @PostMapping("/insert")
	// public Student addStudent(@RequestBody Student student){
	// Student s = st_service.insert(student);
	// return s;
	// }
	// @GetMapping("/fetchall")
	// public List<Student> getall(){
	// return st_service.getall();
	// }
	// @GetMapping("/singlebyid")
	// public Student getbyID(int id) {
	// return st_service.getbyID(id);
	//
	// }
	// @PutMapping("/update/{id}")
	// public Student update(@PathVariable int id,@RequestBody Student student ) {
	// return update(id, student);
	// }
	// @DeleteMapping("/delete/{id}")
	// public void delete(int id) {
	// st_service.delete(id);
	// }
}
