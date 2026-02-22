package Event.Handler.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import Event.Handler.Entity.Attendee;
import Event.Handler.Entity.Registration;
import Event.Handler.Exception.IdNotFoundException;
import Event.Handler.Exception.NoRecordAvailableException;
import Event.Handler.dao.RegistrationDao;
import Event.Handler.dto.ResponseStructure;

@Service
public class RegistrationService {

	@Autowired
	private  RegistrationDao dao;
	
	
	public ResponseEntity<ResponseStructure<Registration>> createRegistration(Registration registration){
		Registration registerAttendee=dao.createRegistration(registration);
		ResponseStructure<Registration> response=new ResponseStructure<Registration>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("event is saved sucessfully");
		response.setData(registration);
		return new ResponseEntity<ResponseStructure<Registration>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Registration>>> getAllRegistration(){
		List<Registration> registrations=dao.getAllRegistration();
		if(!registrations.isEmpty()) {
		ResponseStructure<List<Registration>> response=new ResponseStructure<List<Registration>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("retrived all records from data base");
		response.setData(registrations);
		return new ResponseEntity<ResponseStructure<List<Registration>>>(response, HttpStatus.OK);
		}
		throw new NoRecordAvailableException("records are found in the database");
	}
	
	public ResponseEntity<ResponseStructure<Optional<Registration>>> getRegistrationById(int id){
		Optional<Registration> opt=dao.getRegistrationById(id);
		if(opt.isPresent()) {
			ResponseStructure<Optional<Registration>> response=new ResponseStructure<Optional<Registration>>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("event retrived by id :"+id);
			response.setData(opt);
			return new ResponseEntity<ResponseStructure<Optional<Registration>>>(response, HttpStatus.OK);
		}
		throw new IdNotFoundException("ni records are found with id :"+ id);
	}
	
	public ResponseEntity<ResponseStructure<Registration>> updateRegistration(Registration registration){
		Registration updateRegistration=dao.updateRegistration(registration);
		if(updateRegistration!=null) {
			ResponseStructure<Registration> response=new ResponseStructure<Registration>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Event upadted Sucessfully");
			response.setData(updateRegistration);
			return new ResponseEntity<ResponseStructure<Registration>>(response, HttpStatus.OK);
		}
		throw new NoRecordAvailableException("Unable to update the record as there is no data belongs to the entity");
	}
	
	public ResponseEntity<ResponseStructure<Registration>> deleteRegistration(int id){
		Optional<Registration> opt=dao.getRegistrationById(id);
		if(opt.isPresent()) {
			dao.deleteRegistration(id);
		ResponseStructure<Registration> response=new ResponseStructure<Registration>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Attendee  deleted Sucessfully");
		response.setData(opt.get());
		return new ResponseEntity<ResponseStructure<Registration>>(response, HttpStatus.OK);
		}
	throw new IdNotFoundException("no records found with the id :"+id);
	}
	
	public ResponseEntity<ResponseStructure<Page<Registration>>> getRegistrationByPaginationAndSorting(int pageNumber,int pageSize,String field){
		Page<Registration> event=dao.getRegistrationByPaginationAndSorting(pageNumber,pageSize,field);
		if(!event.isEmpty()) {
		ResponseStructure<Page<Registration>> response=new ResponseStructure<Page<Registration>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Books retrive dy pagination");
		response.setData(event);
		return new ResponseEntity<ResponseStructure<Page<Registration>>>(response, HttpStatus.OK);
		}
		throw new NoRecordAvailableException("Registration are not found");
	}

	public ResponseEntity<ResponseStructure<List<Registration>>> getRegistrationByEventId(int id) {
		List<Registration> registrations=dao.getRegistrationByEventId(id);
		if(registrations.size()>0) {
			ResponseStructure<List<Registration>> response= new ResponseStructure<List<Registration>>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Registrationd retrived by event id : "+id);
			response.setData(registrations);
			return new ResponseEntity<ResponseStructure<List<Registration>>>(response, HttpStatus.OK);
		}
		throw new NoRecordAvailableException("no Registrations found with the event id : "+id);
	}
	
}
