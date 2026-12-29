package hospital;

/** Date, time and room of one appointment. Created and owned by Appointment. */
public class AppointmentDetails {
    private static final String DEFAULT_VALUE = "Not assigned";

    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = isValidText(date) ? date.trim() : DEFAULT_VALUE;
        this.time = isValidText(time) ? time.trim() : DEFAULT_VALUE;
        this.room = isValidText(room) ? room.trim() : DEFAULT_VALUE;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getRoom() {
        return room;
    }

    public void displayInfo() {
        System.out.println("Date: " + date);
        System.out.println("Time: " + time);
        System.out.println("Room: " + room);
    }

    @Override
    public String toString() {
        return "AppointmentDetails{date='" + date + "', time='" + time + "', room='" + room + "'}";
    }

    private static boolean isValidText(String text) {
        return text != null && !text.isBlank();
    }
}
