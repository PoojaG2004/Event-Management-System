package Event.Handler.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import Event.Handler.Entity.Attendee;
import Event.Handler.Entity.Event;
import Event.Handler.Entity.Organizer;
import Event.Handler.Repository.EventRepository;

@Repository
public class EventDao {

	@Autowired
	private EventRepository eventRepository;
	

	public Event createEvent(Event event) {
		return eventRepository.save(event);
	}
	
	
	public List<Event> getAllEvents(){
		return eventRepository.findAll();
	}
	
	public Optional<Event> getEventById(int id) {
		return eventRepository.findById(id);
	}
	
	public Event updateEvent(Event event){
		return eventRepository.save(event);
	}
	
	public void deleteEvent(int id){
		eventRepository.deleteById(id);
	}
	
	public Optional<List<Event>> getEventByOrganizerId(int id){
		return eventRepository.findEventByOrganizerId(id);
	}
	
	
	
	
	public Page<Event> getEventByPaginationAndSorting(int pageNumber,int pageSize,String fields){
		return eventRepository.findAll(PageRequest.of(pageNumber, pageSize,Sort.by(fields).ascending()	));
	}


	public List<Attendee> getAttendeeByEventId(int id) {
		return eventRepository.findAttendeeByEventId(id);
	}
}
