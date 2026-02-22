package Event.Handler.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import Event.Handler.Entity.Organizer;
import Event.Handler.Repository.OrganizierRepository;

@Repository
public class OrganizerDao {

	@Autowired
	private OrganizierRepository organizierRepository;
	
	public Organizer addOrganizer(Organizer organizer) {
		return organizierRepository.save(organizer);
	}
	
	public List<Organizer> getAllOrganizer(){
		return organizierRepository.findAll();
	}
	
	public Optional<Organizer> getOrganizerById(int id) {
		return organizierRepository.findById(id);
	}
	public Organizer updateOrganizer(Organizer organizer) {
		return organizierRepository.save(organizer);
	}
	
	public void deleteOrganizer(int id) {
		organizierRepository.deleteById(id);
	}
	
	public Page<Organizer> getVenueByPaginationAndSorting(int pageNumber,int pageSize,String fields){
		return organizierRepository.findAll(PageRequest.of(pageNumber, pageSize,Sort.by(fields).ascending()	));
	}
}
