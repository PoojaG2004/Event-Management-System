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

import Event.Handler.Entity.Organizer;
import Event.Handler.Entity.Venue;
import Event.Handler.Service.OrganizerService;
import Event.Handler.dto.ResponseStructure;


@RestController
@RequestMapping("/organizer")
public class OrganizerController {

	
	@Autowired
	private OrganizerService organizerService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Organizer>> addorganizer(@RequestBody Organizer organizer){
		return organizerService.addOrganizer(organizer);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Organizer>>> getAllOrganizers(){
		return organizerService.getAllOrganizer();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Optional<Organizer>>> getOrganizerById(@PathVariable int id){
		return organizerService.getOrganizerById(id);
	}
	
	@PostMapping("/updateorganizer")
	public ResponseEntity<ResponseStructure<Organizer>> updateOrganizer(@RequestBody Organizer organizer){
		return organizerService.updateOrganizer(organizer);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Organizer>> deleteOrganizer(@PathVariable int id){
		return organizerService.deleteOrganizer(id);
	}
	
	@GetMapping("/page/{pageNumber}/{pageSize}/{fields}")
	public ResponseEntity<ResponseStructure<Page<Organizer>>> getVenueByPaginationAndSorting(@PathVariable int pageNumber,@PathVariable int pageSize,@PathVariable String fields){
		return organizerService.getVenueByPaginationAndSorting(pageNumber, pageSize, fields);
	}
	
}
