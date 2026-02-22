package Event.Handler.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import Event.Handler.Entity.Attendee;
import Event.Handler.Entity.Event;
import Event.Handler.Entity.Organizer;
import Event.Handler.Entity.Venue;
import Event.Handler.Exception.NoRecordAvailableException;
import Event.Handler.Exception.IdNotFoundException;
import Event.Handler.dao.EventDao;
import Event.Handler.dao.OrganizerDao;
import Event.Handler.dao.VenueDao;
import Event.Handler.dto.ResponseStructure;

@Service
public class EventService {

	@Autowired
	private EventDao dao;
	
	@Autowired
	private VenueDao vdao;
	
	@Autowired
	private OrganizerDao odao;
	
	
	public ResponseEntity<ResponseStructure<Event>> createEvent(Event event){
	    if (event.getVenue() == null) {
	        throw new NoRecordAvailableException("Venue must be provided");
	    }
	    Optional<Venue> venueOpt = vdao.getVenueById(event.getVenue().getId());
	    if (!venueOpt.isPresent()) {
	        throw new NoRecordAvailableException("No Venue record found with id : " + event.getVenue().getId());
	    }
	    event.setVenue(venueOpt.get());

	    if (event.getOrganizer() == null) {
	        throw new NoRecordAvailableException("Organizer must be provided");
	    }
	    Optional<Organizer> organizerOpt = odao.getOrganizerById(event.getOrganizer().getId());
	    if (!organizerOpt.isPresent()) {
	        throw new NoRecordAvailableException("No Organizer record found with id : " + event.getOrganizer().getId());
	    }
	    event.setOrganizer(organizerOpt.get());

	    Event createdEvent = dao.createEvent(event);

	    ResponseStructure<Event> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Event is saved successfully");
	    response.setData(createdEvent);

	    return new ResponseEntity<>(response, HttpStatus.OK);
	}

	
	public ResponseEntity<ResponseStructure<List<Event>>> getAllEvents(){
		List<Event> events=dao.getAllEvents();
		if(!events.isEmpty()) {
		ResponseStructure<List<Event>> response=new ResponseStructure<List<Event>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("retrived all records from data base");
		response.setData(events);
		return new ResponseEntity<ResponseStructure<List<Event>>>(response, HttpStatus.OK);
		}
		throw new NoRecordAvailableException("records are found in the database");
	}
	
	public ResponseEntity<ResponseStructure<Optional<Event>>> getEventById(int id){
		Optional<Event> opt=dao.getEventById(id);
		if(opt.isPresent()) {
			ResponseStructure<Optional<Event>> response=new ResponseStructure<Optional<Event>>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("event retrived by id :"+id);
			response.setData(opt);
			return new ResponseEntity<ResponseStructure<Optional<Event>>>(response, HttpStatus.OK);
		}
		throw new IdNotFoundException("ni records are found with id :"+ id);
	}
	
	public ResponseEntity<ResponseStructure<Event>> updateEvent(Event event){
		Event updateEvent=dao.updateEvent(event);
		if(updateEvent!=null) {
			ResponseStructure<Event> response=new ResponseStructure<Event>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Event upadted Sucessfully");
			response.setData(updateEvent);
			return new ResponseEntity<ResponseStructure<Event>>(response, HttpStatus.OK);
		}
		throw new NoRecordAvailableException("Unable to update the record as there is no data belongs to the entity");
	}
	
	public ResponseEntity<ResponseStructure<Event>> deleteEvent(int id){
		Optional<Event> opt=dao.getEventById(id);
		if(opt.isPresent()) {
			dao.deleteEvent(id);
		ResponseStructure<Event> response=new ResponseStructure<Event>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Event  deleted Sucessfully");
		response.setData(opt.get());
		return new ResponseEntity<ResponseStructure<Event>>(response, HttpStatus.OK);
		}
	throw new IdNotFoundException("no records found with the id :"+id);
	}
	
	public ResponseEntity<ResponseStructure<Optional<List<Event>>>> getEventByOrganizerId(int id){
		Optional<List<Event>> opt=dao.getEventByOrganizerId(id);
		if(opt.isPresent()) {
			ResponseStructure<Optional<List<Event>>> response=new ResponseStructure<Optional<List<Event>>>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Sucessfull");
			response.setData(opt);
			return new ResponseEntity<ResponseStructure<Optional<List<Event>>>>(response, HttpStatus.OK);
		}
		throw new NoRecordAvailableException("No record found with the oragnizer id : "+id);
	}
	
	public ResponseEntity<ResponseStructure<Page<Event>>> getEventByPaginationAndSorting(int pageNumber,int pageSize,String field){
		Page<Event> event=dao.getEventByPaginationAndSorting(pageNumber,pageSize,field);
		if(!event.isEmpty()) {
		ResponseStructure<Page<Event>> response=new ResponseStructure<Page<Event>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Books retrive dy pagination");
		response.setData(event);
		return new ResponseEntity<ResponseStructure<Page<Event>>>(response, HttpStatus.OK);
		}
		throw new NoRecordAvailableException("NO Events are found");
	}

	public ResponseEntity<ResponseStructure<List<Attendee>>> getAttendeeByEventId(int id) {
		List<Attendee> attendee=dao.getAttendeeByEventId(id);
		if(attendee.size()>0) {
			ResponseStructure<List<Attendee>> response=new ResponseStructure<List<Attendee>>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Attendee is retrived by event id");
			response.setData(attendee);
			return new ResponseEntity<ResponseStructure<List<Attendee>>>(response, HttpStatus.OK);
		}
		throw new NoRecordAvailableException("NO Attende Record foun in the data base");
	}
}
