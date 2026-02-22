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

import Event.Handler.Entity.Event;
import Event.Handler.Entity.Venue;
import Event.Handler.Service.VenueService;
import Event.Handler.dto.ResponseStructure;

@RestController
@RequestMapping("/venue")
public class VenueController {

	@Autowired
	private VenueService venueService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Venue>> addVenue(@RequestBody Venue venue){
		return venueService.addVenue(venue);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Venue>>> getAllVenue(){
		return venueService.getAllVenue();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Optional<Venue>>> getVenueById(@PathVariable int id){
		return venueService.getVenueById(id);
	}
	
	@PostMapping("/updatevenue")
	public ResponseEntity<ResponseStructure<Venue>> updateVenue(@RequestBody Venue venue){
		return venueService.updateVenue(venue);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteVenue(@PathVariable int id){
		return venueService.deleteVenue(id);
	}
	
	@GetMapping("/location/{location}")
	public ResponseEntity<ResponseStructure<Venue>> getVenueByLOcation(@PathVariable String location){
		return venueService.getVenueByLocation(location);
	}
	
	@GetMapping("/events/{id}")
	public ResponseEntity<ResponseStructure<List<Event>>> getEventByVenueId(@PathVariable int id){
		return venueService.getEventByVenueById(id);
	}
	
	@GetMapping("/pages/{pageNumber}/{pageSize}/{fields}")
	public ResponseEntity<ResponseStructure<Page<Venue>>> getVenueByPaginationAndSorting(@PathVariable int pageNumber,@PathVariable int pageSize,@PathVariable String fields){
		return venueService.getVenueByPaginationAndSorting(pageNumber,pageSize,fields);
	}
	
	
	
}
