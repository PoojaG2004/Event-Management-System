package Event.Handler.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import Event.Handler.Entity.Event;
import Event.Handler.Entity.Organizer;
import Event.Handler.Entity.Venue;
import Event.Handler.Repository.EventRepository;
import Event.Handler.Repository.OrganizierRepository;
import Event.Handler.Repository.VenueRepository;

@Repository
public class VenueDao {
	
	
	@Autowired
	private VenueRepository venueRepository;
	
	public Venue addVenue(Venue venu) {
		return venueRepository.save(venu);
	}
	
	public List<Venue> getAllVenue(){
		return venueRepository.findAll();
	}
	
	public Optional<Venue> getVenueById(int id){
		return venueRepository.findById(id);
	}
	
	public Venue updateVenue(Venue venue) {
		return venueRepository.save(venue);
	}
	
	
	public void deleteVenue(int id) {
		venueRepository.deleteById(id);
	}
	
	public Optional<Venue> getVenueByLocation(String location) {
		return venueRepository.findByLocation(location);
	}
	
	public Page<Venue> getVenueByPaginationAndSorting(int pageNumber,int pageSize,String field){
		return venueRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field)));
	}

	public List<Event> getEventByVenueId(int id){
		return venueRepository.findEventByVenueId(id);
	}
	
	
}
