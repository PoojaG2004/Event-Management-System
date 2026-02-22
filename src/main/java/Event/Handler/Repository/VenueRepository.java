package Event.Handler.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import Event.Handler.Entity.Event;
import Event.Handler.Entity.Venue;

public interface VenueRepository extends JpaRepository<Venue, Integer>{

	public Optional<Venue> findByLocation(String location);

	@Query("select v.events from Venue v where v.id=:id")
	public List<Event> findEventByVenueId(int id);
}
