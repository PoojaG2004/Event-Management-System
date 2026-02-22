package Event.Handler.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import Event.Handler.Entity.Attendee;
import Event.Handler.Entity.Registration;
import Event.Handler.Repository.AttendeeRepository;
import Event.Handler.dto.ResponseStructure;

@Repository
public class AttendeDao {
	
	@Autowired
	private AttendeeRepository attendeeRepository;

	public Attendee registerAttendee(Attendee attendee){
		return attendeeRepository.save(attendee);
	}
	public List<Attendee> getAllAttendee(){
		return attendeeRepository.findAll();
	}
	public Optional<Attendee> getAttendeeById(int id) {
		return attendeeRepository.findById(id);
	}
	
	public Attendee updateAttendee(Attendee attendee) {
		return attendeeRepository.save(attendee);
	}
	
	public void deleteAttendee(int id) {
		attendeeRepository.deleteById(id);
	}
	
	public Page<Attendee> getAttendeeByPaginationAndSorting(int pageNumber,int pageSize,String fields){
		return attendeeRepository.findAll(PageRequest.of(pageNumber, pageSize,Sort.by(fields).ascending()	)); 
	}
	public List<Attendee> getAttendeeByContact(long contact) {
		return attendeeRepository.findAttendeeByContact(contact);
	}
	public Registration getRegistrationByAttendee(Attendee attendee) {
		return attendeeRepository.findRegistrationByAttendee(attendee);
	}
}
