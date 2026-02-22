package Event.Handler.EventController;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Event.Handler.Entity.Attendee;
import Event.Handler.Entity.Event;
import Event.Handler.Entity.Organizer;
import Event.Handler.Entity.Venue;
import Event.Handler.Service.EventService;
import Event.Handler.dto.ResponseStructure;

@RestController
@RequestMapping("/event")
public class EventController {
	
	@Autowired
	private EventService eventService;

	@PostMapping
	public ResponseEntity<ResponseStructure<Event>> createEvent(@RequestBody Event event){
		return eventService.createEvent(event);
	}
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Event>>> getAllEvents(){
		return eventService.getAllEvents();
	}
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Optional<Event>>> getEventById(@PathVariable int id) {
		return eventService.getEventById(id);
	}
	@PostMapping("/update")
	public ResponseEntity<ResponseStructure<Event>> updateEvent(@RequestBody Event event){
		return eventService.updateEvent(event);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Event>> deleteEvent(@PathVariable int id){
		return eventService.deleteEvent(id);
	}
	
	@GetMapping("/org/{id}")
	public ResponseEntity<ResponseStructure<Optional<List<Event>>>> getEventByOrganizerId(@PathVariable int id){
		return eventService.getEventByOrganizerId(id);
	}
	
	@GetMapping("/attendee/{id}")
	public ResponseEntity<ResponseStructure<List<Attendee>>> getAttendeeByEventId(@PathVariable int id){
		return eventService.getAttendeeByEventId(id);
	}

	
	@GetMapping("/page/{pageNumber}/{pageSize}/{fields}")
	public ResponseEntity<ResponseStructure<Page<Event>>> getVenueByPaginationAndSorting(@PathVariable int pageNumber,@PathVariable int pageSize,@PathVariable String fields){
		return eventService.getEventByPaginationAndSorting(pageNumber, pageSize, fields);
	}
}
