package Event.Handler.Entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Registration {

		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private int id;
		private LocalDate registrationDate;
		
		@ManyToOne
		@JoinColumn
		private Attendee attendee;
		
		@ManyToOne
		@JoinColumn
		private Event event;
		
		
		
		public Attendee getAttendee() {
			return attendee;
		}
		public void setAttendee(Attendee attendee) {
			this.attendee = attendee;
		}
		public Event getEvent() {
			return event;
		}
		public void setEvent(Event event) {
			this.event = event;
		}
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public LocalDate getRegistrationDate() {
			return registrationDate;
		}
		public void setRegistrationDate(LocalDate registrationDate) {
			this.registrationDate = registrationDate;
		}
		
		
}
