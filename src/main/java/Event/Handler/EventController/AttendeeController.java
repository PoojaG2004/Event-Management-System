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
import Event.Handler.Entity.Organizer;
import Event.Handler.Entity.Registration;
import Event.Handler.Service.AttendeeService;
import Event.Handler.dto.ResponseStructure;

@RestController
@RequestMapping("/attendee")
public class AttendeeController {

	@Autowired
	private AttendeeService attendeeService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Attendee>> registerAttende(@RequestBody Attendee attendee){
		return attendeeService.registerAttendee(attendee);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Attendee>>> getAllAttendee(){
		return attendeeService.getAllAttendee();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Optional<Attendee>>> getAttendeeById(@PathVariable int id){
		return attendeeService.getAttendeeById(id);
	}
	
	@PostMapping("/updateattendee")
	public ResponseEntity<ResponseStructure<Attendee>> updateAttendee(@RequestBody Attendee attendee){
		return attendeeService.updateAttendee(attendee);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Attendee>> deleteAttendee(@PathVariable int id){
		return attendeeService.deleteAttendee(id);
	}
	
	@GetMapping("/contact/{contact}")
	public ResponseEntity<ResponseStructure<List<Attendee>>> getAttendeeByContact(@PathVariable long contact){
		return attendeeService.getAttendeeByContact(contact);
	}
	
	@GetMapping("/registration/{id}")
	public ResponseEntity<ResponseStructure<Registration>> getRegistrationByAttendee(@PathVariable int id){
		return attendeeService.getRegistrationByAttendee(id);
	}
	
	
	@GetMapping("/page/{pageNumber}/{pageSize}/{fields}")
	public ResponseEntity<ResponseStructure<Page<Attendee>>> getVenueByPaginationAndSorting(@PathVariable int pageNumber,@PathVariable int pageSize,@PathVariable String fields){
		return attendeeService.getAttendeeByPaginationAndSorting(pageNumber, pageSize, fields);
	}
	
}
