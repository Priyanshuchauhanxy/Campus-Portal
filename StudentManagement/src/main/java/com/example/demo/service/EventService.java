package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Event;
import com.example.demo.repo.EventRepo;

@Service
public class EventService {

	@Autowired
	private EventRepo erepo;
	
	public Event insertEvent(Event event) {
		
		return erepo.save(event);
		
	}
	public List<Event> getAllEvents() {

        return erepo.findAll();
    }
	
	public List<Event> getUpcomingEvents() {
		return erepo.findByEventDateGreaterThanEqual(LocalDate.now());
	}
	 
	public Event getEventById(Long id) {
		return erepo.findById(id).orElse(null);
	}
	 
	public void deleteEvent(Long id) {
		erepo.deleteById(id);
	}
}
