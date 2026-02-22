package Event.Handler.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import Event.Handler.Entity.Registration;

public interface RegistrationRepository extends JpaRepository<Registration, Integer>{

	@Query("select r from Registration r where r.event.id=:id")
	List<Registration> getRegistrationByEventId(int id);

}
