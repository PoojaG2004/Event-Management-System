package Event.Handler.Service;

import java.util.List;
import java.util.Optional;

import org.hibernate.cache.NoCacheRegionFactoryAvailableException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import Event.Handler.Entity.Event;
import Event.Handler.Entity.Organizer;
import Event.Handler.Entity.Venue;
import Event.Handler.dao.VenueDao;
import Event.Handler.dto.ResponseStructure;
import Event.Handler.Exception.*;
import Event.Handler.Exception.IdNotFoundException;

@Service
public class VenueService {

	@Autowired
	private VenueDao dao;
	
	public ResponseEntity<ResponseStructure<Venue>> addVenue(Venue venue){
		Venue addVenue=dao.addVenue(venue);
		ResponseStructure<Venue> response=new ResponseStructure<Venue>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("venue deeatils updated sucessfully");
		response.setData(addVenue);
		return new ResponseEntity<ResponseStructure<Venue>>(response, HttpStatus.OK);
	}
	
	
	public ResponseEntity<ResponseStructure<List<Venue>>> getAllVenue(){
		List<Venue> listVenue=dao.getAllVenue();
		if(!listVenue.isEmpty()) {
		ResponseStructure<List<Venue>> response=new ResponseStructure<List<Venue>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("retrived all the venues");
		response.setData(listVenue);
		return new ResponseEntity<ResponseStructure<List<Venue>>>(response, HttpStatus.OK);
		}
		throw new NoRecordAvailableException("records are found in the database");
	}
	
	
	public ResponseEntity<ResponseStructure<Optional<Venue>>> getVenueById(int id){
		Optional<Venue> opt=dao.getVenueById(id);
		if(opt.isPresent()) {
		ResponseStructure<Optional<Venue>> response=new ResponseStructure<Optional<Venue>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("venue retrived by id :"+id);
		response.setData(opt);
		return new ResponseEntity<ResponseStructure<Optional<Venue>>>(response,HttpStatus.OK);
		}
	throw new IdNotFoundException("no records found with the id :"+id);
	}
	
	
	public ResponseEntity<ResponseStructure<Venue>> updateVenue(Venue venue){
		Venue updateVenue=dao.updateVenue(venue);
		if(updateVenue!=null) {
		ResponseStructure<Venue> response=new ResponseStructure<Venue>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Record updated sucessfully");
		response.setData(updateVenue);
		return new ResponseEntity<ResponseStructure<Venue>>(response, HttpStatus.OK);
		}
		throw new NoRecordAvailableException("records are found in the database");
	}
	
	public ResponseEntity<ResponseStructure<String>> deleteVenue(int id){
		Optional<Venue> opt=dao.getVenueById(id);
		if(opt.isPresent()) {
			dao.deleteVenue(id);
		ResponseStructure<String> response=new ResponseStructure<String>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("venue deleted by id :"+id);
		response.setData("record Deleted sucessfully");
		return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.OK);
		}
	throw new IdNotFoundException("no records found with the id :"+id);
	}
	
	public ResponseEntity<ResponseStructure<Venue>> getVenueByLocation(String location){
		Optional<Venue> opt=dao.getVenueByLocation(location);
		if(opt.isPresent()) {
			ResponseStructure<Venue> response=new ResponseStructure<Venue>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("venue retrived by location :"+location);
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Venue>>(response, HttpStatus.OK);
		}
		throw new NoRecordAvailableException("records are found in the database within the location :"+location);
	}
	
//	public ResponseEntity<ResponseStructure<Venue>> getEventByVenueId(int id ){
//		Optional<Venue> opt=dao.getVenueById(id);
//		if(opt.isPresent()) {
//		ResponseStructure<Optional<Venue>> response=new ResponseStructure<Optional<Venue>>();
//		Event getEvent=dao.getEventByVenueId(id);
//		response.setStatusCode(HttpStatus.OK.value());
//		response.setMessage("venue retrived by id :"+id);
//		response.setData(opt);
//		return new ResponseEntity<ResponseStructure<Venue>>(HttpStatus.OK);
//		}
//	throw new IdNotFoundException("no records found with the id :"+id);
//	}

	public ResponseEntity<ResponseStructure<Page<Venue>>> getVenueByPaginationAndSorting(int pageNumber,int pageSize,String field){
		Page<Venue> venue=dao.getVenueByPaginationAndSorting(pageNumber,pageSize,field);
		if(!venue.isEmpty()) {
		ResponseStructure<Page<Venue>> response=new ResponseStructure<Page<Venue>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Books retrive dy pagination");
		response.setData(venue);
		return new ResponseEntity<ResponseStructure<Page<Venue>>>(response, HttpStatus.OK);
		}
		throw new NoRecordAvailableException("NO venues are found");
	}


	public ResponseEntity<ResponseStructure<List<Event>>> getEventByVenueById(int id) {
		List<Event> event=dao.getEventByVenueId(id);
		if(event.size()>0) {
			ResponseStructure<List<Event>> response=new ResponseStructure<List<Event>>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Events retived by Venue id");
			response.setData(event);
			return new ResponseEntity<ResponseStructure<List<Event>>>(response, HttpStatus.OK);
		}
		throw new NoRecordAvailableException("NO wvwnts found in the venue");
	}
	
}
