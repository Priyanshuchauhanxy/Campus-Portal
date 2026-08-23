package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.stereotype.Controller;

import com.example.demo.model.Event;
import com.example.demo.model.Student;
import com.example.demo.service.EventService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class EventController {

	@Autowired
	private EventService eservice;

	@GetMapping("/events/new")
	public String showEventForm(
			HttpSession session,
			Model model) {

		Student student = (Student) session.getAttribute("student");

		if (student == null) {
			return "redirect:/student/login";
		}
		model.addAttribute("event", new Event());
		return "event-form";
	}

	@PostMapping("/events/create")
	public String createEvent(
			@Valid @ModelAttribute("event") Event event,
			BindingResult result,
			HttpSession session) {

		Student student = (Student) session.getAttribute("student");

		if (student == null) {
			return "redirect:/student/login";
		}

		if (result.hasErrors()) {
			return "event-form";
		}

		eservice.insertEvent(event);
		return "redirect:/student/dashboard";
	}

}
