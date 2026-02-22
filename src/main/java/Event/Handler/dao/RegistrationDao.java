package Event.Handler.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import Event.Handler.Entity.Registration;
import Event.Handler.Repository.RegistrationRepository;

@Repository
public class RegistrationDao {

	@Autowired
	private  RegistrationRepository registrationRepository;
	
	public Registration createRegistration(Registration registration) {
		return registrationRepository.save(registration);
	}

	public List<Registration> getAllRegistration() {
		return registrationRepository.findAll();
	}

	public Optional<Registration> getRegistrationById(int id) {
		return registrationRepository.findById(id);
	}

	public Registration updateRegistration(Registration registration) {
		return registrationRepository.save(registration);
	}

	public void deleteRegistration(int id) {
		registrationRepository.deleteById(id);
	}

	public Page<Registration> getRegistrationByPaginationAndSorting(int pageNumber, int pageSize, String fields) {
		return registrationRepository.findAll(PageRequest.of(pageNumber, pageSize,Sort.by(fields).ascending()	)); 
	}

	public List<Registration> getRegistrationByEventId(int id) {
		return registrationRepository.getRegistrationByEventId(id);
	}
}
