package Event.Handler.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import Event.Handler.Entity.Attendee;
import Event.Handler.Entity.Registration;

public interface AttendeeRepository extends JpaRepository<Attendee, Integer>{

	List<Attendee> findAttendeeByContact(long contact);

	@Query("select r from Registration r where r.attendee =:attendee")
	Registration findRegistrationByAttendee(Attendee attendee);

		


}
