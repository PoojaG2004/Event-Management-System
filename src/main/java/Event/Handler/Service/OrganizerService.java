package Event.Handler.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import Event.Handler.Entity.Organizer;
import Event.Handler.Entity.Venue;
import Event.Handler.Exception.IdNotFoundException;
import Event.Handler.Exception.NoRecordAvailableException;
import Event.Handler.dao.OrganizerDao;
import Event.Handler.dto.ResponseStructure;

@Service
public class OrganizerService {
	
	@Autowired
	private OrganizerDao dao;
	
	public ResponseEntity<ResponseStructure<Organizer>> addOrganizer(Organizer organizer){
		Organizer addorganizer=dao.addOrganizer(organizer);
		ResponseStructure<Organizer> response=new ResponseStructure<Organizer>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Organizer added sucessfully");
		response.setData(addorganizer);
		return new ResponseEntity<ResponseStructure<Organizer>>(response, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Organizer>>> getAllOrganizer(){
		List<Organizer> getAllOrganizer=dao.getAllOrganizer();
		if(!getAllOrganizer.isEmpty()) {
		ResponseStructure<List<Organizer>> response=new ResponseStructure<List<Organizer>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("retrived all data from data base");
		response.setData(getAllOrganizer);
		return new ResponseEntity<ResponseStructure<List<Organizer>>>(response, HttpStatus.OK);
		}
		throw new NoRecordAvailableException("No records found in the data base");
	}
	
	public ResponseEntity<ResponseStructure<Optional<Organizer>>> getOrganizerById(int id){
		Optional<Organizer> opt=dao.getOrganizerById(id);
		if(opt.isPresent()) {
		ResponseStructure<Optional<Organizer>> response=new ResponseStructure<Optional<Organizer>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Organizer ret4ived wiht id :"+id);
		response.setData(opt);
		return new ResponseEntity<ResponseStructure<Optional<Organizer>>>(response, HttpStatus.OK);
		}
		throw new IdNotFoundException("NO Organizer found with id :"+id);
	}
	
	public ResponseEntity<ResponseStructure<Organizer>> updateOrganizer(Organizer organizer){
		Organizer updateOrganizer=dao.updateOrganizer(organizer);
		if(updateOrganizer!=null) {
		ResponseStructure<Organizer> response=new ResponseStructure<Organizer>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Record updated sucessfully");
		response.setData(updateOrganizer);
		return new ResponseEntity<ResponseStructure<Organizer>>(response, HttpStatus.OK);
		}
		throw new NoRecordAvailableException("records are found in the database");
	}
	
	public ResponseEntity<ResponseStructure<Organizer>> deleteOrganizer(int id){
		Optional<Organizer> opt=dao.getOrganizerById(id);
		if(opt.isPresent()) {
			dao.deleteOrganizer(id);
		ResponseStructure<Organizer> response=new ResponseStructure<Organizer>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("organizer deleted by id :"+id);
		response.setData(opt.get());
		return new ResponseEntity<ResponseStructure<Organizer>>(response, HttpStatus.OK);
		}
	throw new IdNotFoundException("no records found with the id :"+id);
	}
	
	
	public ResponseEntity<ResponseStructure<Page<Organizer>>> getVenueByPaginationAndSorting(int pageNumber,int pageSize,String field){
		Page<Organizer> venue=dao.getVenueByPaginationAndSorting(pageNumber,pageSize,field);
		if(!venue.isEmpty()) {
		ResponseStructure<Page<Organizer>> response=new ResponseStructure<Page<Organizer>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Books retrive dy pagination");
		response.setData(venue);
		return new ResponseEntity<ResponseStructure<Page<Organizer>>>(response, HttpStatus.OK);
		}
		throw new NoRecordAvailableException("NO venues are found");
	}
}
