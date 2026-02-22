package Event.Handler.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import Event.Handler.Entity.Attendee;
import Event.Handler.Entity.Event;

public interface EventRepository extends JpaRepository<Event, Integer>{

	Optional<List<Event>> findEventByOrganizerId(int id);

	 @Query("select e.attendee from Event e where e.id = :id")
	    List<Attendee> findAttendeeByEventId(int id);


}
