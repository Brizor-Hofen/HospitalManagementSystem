public class Appointment {
    private Patient patient;
    private Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room){
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() {
        return patient;
    }
    public Doctor getDoctor() {
        return doctor;
    }
    public AppointmentDetails getDetails() {
        return details;
    }

    public String displayinfo(){
        String patientInfo = (patient != null) ? patient.displayinfo() : "No patient";
        String doctorInfo = (doctor != null) ? doctor.displayinfo() : "No doctor";
        return "Appointment: " + details.displayinfo() + "\n" + "  Patient: " + patientInfo + "\n" + "  Doctor: " + doctorInfo;
    }

    @Override
    public String toString() {
        return displayinfo();
    }
}
