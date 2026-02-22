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
import Event.Handler.Entity.Registration;
import Event.Handler.Exception.IdNotFoundException;
import Event.Handler.Exception.NoRecordAvailableException;
import Event.Handler.dao.AttendeDao;
import Event.Handler.dto.ResponseStructure;

@Service
public class AttendeeService {

	@Autowired
	private AttendeDao dao;
	
	
	public ResponseEntity<ResponseStructure<Attendee>> registerAttendee(Attendee attendee){
		Attendee registerAttendee=dao.registerAttendee(attendee);
		ResponseStructure<Attendee> response=new ResponseStructure<Attendee>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("event is saved sucessfully");
		response.setData(attendee);
		return new ResponseEntity<ResponseStructure<Attendee>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Attendee>>> getAllAttendee(){
		List<Attendee> events=dao.getAllAttendee();
		if(!events.isEmpty()) {
		ResponseStructure<List<Attendee>> response=new ResponseStructure<List<Attendee>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("retrived all records from data base");
		response.setData(events);
		return new ResponseEntity<ResponseStructure<List<Attendee>>>(response, HttpStatus.OK);
		}
		throw new NoRecordAvailableException("records are found in the database");
	}
	
	public ResponseEntity<ResponseStructure<Optional<Attendee>>> getAttendeeById(int id){
		Optional<Attendee> opt=dao.getAttendeeById(id);
		if(opt.isPresent()) {
			ResponseStructure<Optional<Attendee>> response=new ResponseStructure<Optional<Attendee>>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("event retrived by id :"+id);
			response.setData(opt);
			return new ResponseEntity<ResponseStructure<Optional<Attendee>>>(response, HttpStatus.OK);
		}
		throw new IdNotFoundException("ni records are found with id :"+ id);
	}
	
	public ResponseEntity<ResponseStructure<Attendee>> updateAttendee(Attendee attendee){
		Attendee updateEvent=dao.updateAttendee(attendee);
		if(updateEvent!=null) {
			ResponseStructure<Attendee> response=new ResponseStructure<Attendee>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Event upadted Sucessfully");
			response.setData(updateEvent);
			return new ResponseEntity<ResponseStructure<Attendee>>(response, HttpStatus.OK);
		}
		throw new NoRecordAvailableException("Unable to update the record as there is no data belongs to the entity");
	}
	
	public ResponseEntity<ResponseStructure<Attendee>> deleteAttendee(int id){
		Optional<Attendee> opt=dao.getAttendeeById(id);
		if(opt.isPresent()) {
			dao.deleteAttendee(id);
		ResponseStructure<Attendee> response=new ResponseStructure<Attendee>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Attendee  deleted Sucessfully");
		response.setData(opt.get());
		return new ResponseEntity<ResponseStructure<Attendee>>(response, HttpStatus.OK);
		}
	throw new IdNotFoundException("no records found with the id :"+id);
	}
//	
//	public ResponseEntity<ResponseStructure<Optional<List<Attendee>>>> getEventByOrganizerId(int id){
//		Optional<List<Attendee>> opt=dao.getEventByOrganizerId(id);
//		if(opt.isPresent()) {
//			ResponseStructure<Optional<List<Attendee>>> response=new ResponseStructure<Optional<List<Attendee>>>();
//			response.setStatusCode(HttpStatus.OK.value());
//			response.setMessage("Sucessfull");
//			response.setData(opt);
//			return new ResponseEntity<ResponseStructure<Optional<List<Attendee>>>>(response, HttpStatus.OK);
//		}
//		throw new NoRecordAvailableException("No record found with the oragnizer id : "+id);
//	}
//	
	public ResponseEntity<ResponseStructure<Page<Attendee>>> getAttendeeByPaginationAndSorting(int pageNumber,int pageSize,String field){
		Page<Attendee> event=dao.getAttendeeByPaginationAndSorting(pageNumber,pageSize,field);
		if(!event.isEmpty()) {
		ResponseStructure<Page<Attendee>> response=new ResponseStructure<Page<Attendee>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Books retrive dy pagination");
		response.setData(event);
		return new ResponseEntity<ResponseStructure<Page<Attendee>>>(response, HttpStatus.OK);
		}
		throw new NoRecordAvailableException("NO Attendee are found");
	}

	public ResponseEntity<ResponseStructure<List<Attendee>>> getAttendeeByContact(long contact) {
		List<Attendee> attendee=dao.getAttendeeByContact(contact);
		if(attendee.size()>0) {
			ResponseStructure<List<Attendee>> response=new ResponseStructure<List<Attendee>>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Attendee  deleted Sucessfully");
			response.setData(attendee);
			return new ResponseEntity<ResponseStructure<List<Attendee>>>(response, HttpStatus.OK);
			}
		throw new IdNotFoundException("no records found with contact info ");
	}

	public ResponseEntity<ResponseStructure<Registration>> getRegistrationByAttendee(int id) {
	    Optional<Attendee> attendeeOpt = dao.getAttendeeById(id);

	    if (attendeeOpt.isPresent()) {
	        Attendee attendee = attendeeOpt.get(); // ✅ Extracting Attendee
	        Registration registration = dao.getRegistrationByAttendee(attendee);

	        if (registration != null) {
	            ResponseStructure<Registration> response = new ResponseStructure<>();
	            response.setStatusCode(HttpStatus.OK.value());
	            response.setMessage("Registration retrieved by Attendee");
	            response.setData(registration);
	            return new ResponseEntity<>(response, HttpStatus.OK);
	        }
	    }

	    throw new NoRecordAvailableException("No registration found for the attendee");
	}


}
