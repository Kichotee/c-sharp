import java.time.LocalDate;
import java.time.LocalDateTime;

class AppointmentScheduler {
    public LocalDateTime schedule(String appointmentDateDescription) {
        return LocalDateTime.parse(appointmentDateDescription);
    }

    public boolean hasPassed(LocalDateTime appointmentDate) {
        LocalDateTime today = new LocalDateTime().now();
       return today.isAfter(appointmentDate);

    }

    public boolean isAfternoonAppointment(LocalDateTime appointmentDate) {
       return appointmentDate.getHour() > 12;
    }

    public String getDescription(LocalDateTime appointmentDate) {
        boolean amOrPm = isAfternoonAppointment(appointmentDate) ? "PM": "AM";
        return String.format("You have an appointment on %s, %s %s, %s, at %s:%s", appointmentDate.getDayOfTheWeek(),appointmentDate.getMonth(),appointmentDate.getDayOfTheMonth(), appointmentDate.getYear(),  appointmentDate.getHour(), appointmentDate.getMinute(), amOrPm);
    }

    public LocalDate getAnniversaryDate() {
        return LocalDate.of(2026, 9, 15)
    }
}
