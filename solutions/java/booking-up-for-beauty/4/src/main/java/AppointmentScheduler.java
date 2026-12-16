import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

class AppointmentScheduler {
    public LocalDateTime schedule(String appointmentDateDescription) {
        return LocalDateTime.parse(appointmentDateDescription);
    }

    public boolean hasPassed(LocalDateTime appointmentDate) {
        return LocalDateTime.now().isAfter(appointmentDate);
    }
    public boolean isAfternoonAppointment(LocalDateTime appointmentDate) {
        int hour=appointmentDate.getHour();
        return hour >=12 && hour <= 18;
    }

    public String getDescription(LocalDateTime appointmentDate) {
        DateTimeFormatter formatter;
        formatter = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy, 'at' h:mm a", Locale.US);
        return "You have an appointment on " + appointmentDate.format(formatter) + ".";
    }

    public LocalDate getAnniversaryDate() {
        return LocalDate.of(2026, 9, 15);
    }
}
