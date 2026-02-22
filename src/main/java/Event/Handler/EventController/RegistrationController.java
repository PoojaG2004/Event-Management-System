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
import Event.Handler.Entity.Registration;
import Event.Handler.Service.RegistrationService;
import Event.Handler.dto.ResponseStructure;

@RestController
@RequestMapping("/registration")
public class RegistrationController {

	@Autowired
	private RegistrationService registrationService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Registration>> createRegistration(@RequestBody Registration registration){
		return registrationService.createRegistration(registration);
	}
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Registration>>> getAllRegistration(){
		return registrationService.getAllRegistration()	;
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Optional<Registration>>> getAllRegistrationById(@PathVariable int id){
		return registrationService.getRegistrationById(id);
	}
	
	@PostMapping("/updateregistration")
	public ResponseEntity<ResponseStructure<Registration>> updateRegistration(@RequestBody Registration registration){
		return registrationService.updateRegistration(registration);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Registration>> deleteRegistration(@PathVariable int id){
		return registrationService.deleteRegistration(id);
	}
	
	@GetMapping("/page/{pageNumber}/{pageSize}/{fields}")
	public ResponseEntity<ResponseStructure<Page<Registration>>> getVenueByPaginationAndSorting(@PathVariable int pageNumber,@PathVariable int pageSize,@PathVariable String fields){
		return registrationService.getRegistrationByPaginationAndSorting(pageNumber, pageSize, fields);
	}
	
	@GetMapping("/event/{id}")
	public ResponseEntity<ResponseStructure<List<Registration>>> getRegistrationByEventId(@PathVariable int id){
		return registrationService.getRegistrationByEventId(id);
	}
}
