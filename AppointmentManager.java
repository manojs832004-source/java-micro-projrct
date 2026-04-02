import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class AppointmentManager {
    
    // In-memory storage
    private static List<AppointmentRequest> requests = new ArrayList<>();
    private static List<Appointment> appointments = new ArrayList<>();
    private static int requestIdCounter = 1;
    private static int appointmentIdCounter = 1;
    
    // Registered doctors (updated from hardcoded to user-registered)
    private static List<Doctor> registeredDoctors = new ArrayList<>();
    
    // Register a new doctor
    public static boolean registerDoctor(String doctorId, String name, String specialty, String password) {
        for (Doctor doc : registeredDoctors) {
            if (doc.id.equals(doctorId)) {
                return false; // Doctor already registered
            }
        }
        Doctor newDoctor = new Doctor(doctorId, name, specialty, password);
        registeredDoctors.add(newDoctor);
        return true;
    }
    
    // Login doctor
    public static Doctor loginDoctor(String doctorId, String password) {
        for (Doctor doc : registeredDoctors) {
            if (doc.id.equals(doctorId) && doc.password.equals(password)) {
                return doc;
            }
        }
        return null;
    }
    
    // Get all doctors
    public static List<Doctor> getAllDoctors() {
        return new ArrayList<>(registeredDoctors);
    }
    
    // Get doctor by ID
    public static Doctor getDoctorById(String doctorId) {
        for (Doctor doctor : registeredDoctors) {
            if (doctor.id.equals(doctorId)) {
                return doctor;
            }
        }
        return null;
    }
    
    // Create appointment request
    public static AppointmentRequest createRequest(String patientId, String patientName, 
                                                    String doctorId, String date, 
                                                    String time, String reason) {
        AppointmentRequest request = new AppointmentRequest(
            String.valueOf(requestIdCounter++),
            patientId,
            patientName,
            doctorId,
            date,
            time,
            reason,
            "PENDING"
        );
        requests.add(request);
        return request;
    }
    
    // Get requests for a specific doctor
    public static List<AppointmentRequest> getRequestsForDoctor(String doctorId) {
        List<AppointmentRequest> doctorRequests = new ArrayList<>();
        for (AppointmentRequest req : requests) {
            if (req.doctorId.equals(doctorId)) {
                doctorRequests.add(req);
            }
        }
        return doctorRequests;
    }
    
    // Get requests by a patient
    public static List<AppointmentRequest> getRequestsByPatient(String patientId) {
        List<AppointmentRequest> patientRequests = new ArrayList<>();
        for (AppointmentRequest req : requests) {
            if (req.patientId.equals(patientId)) {
                patientRequests.add(req);
            }
        }
        return patientRequests;
    }
    
    // Accept appointment request
    public static boolean acceptRequest(String requestId) {
        for (AppointmentRequest req : requests) {
            if (req.id.equals(requestId)) {
                req.status = "ACCEPTED";
                
                // Create appointment
                Appointment apt = new Appointment(
                    String.valueOf(appointmentIdCounter++),
                    req.patientId,
                    req.patientName,
                    req.doctorId,
                    req.date,
                    req.time,
                    req.reason,
                    "SCHEDULED"
                );
                appointments.add(apt);
                return true;
            }
        }
        return false;
    }
    
    // Reject appointment request
    public static boolean rejectRequest(String requestId) {
        for (AppointmentRequest req : requests) {
            if (req.id.equals(requestId)) {
                req.status = "REJECTED";
                return true;
            }
        }
        return false;
    }
    
    // Get appointments for a doctor
    public static List<Appointment> getAppointmentsForDoctor(String doctorId) {
        List<Appointment> doctorApts = new ArrayList<>();
        for (Appointment apt : appointments) {
            if (apt.doctorId.equals(doctorId)) {
                doctorApts.add(apt);
            }
        }
        return doctorApts;
    }
    
    // Get appointments for a patient
    public static List<Appointment> getAppointmentsForPatient(String patientId) {
        List<Appointment> patientApts = new ArrayList<>();
        for (Appointment apt : appointments) {
            if (apt.patientId.equals(patientId)) {
                patientApts.add(apt);
            }
        }
        return patientApts;
    }
    
    // Inner classes for data models
    public static class Doctor {
        public String id;
        public String name;
        public String specialty;
        public String password;
        
        public Doctor(String id, String name, String specialty, String password) {
            this.id = id;
            this.name = name;
            this.specialty = specialty;
            this.password = password;
        }
    }
    
    public static class AppointmentRequest {
        public String id;
        public String patientId;
        public String patientName;
        public String doctorId;
        public String date;
        public String time;
        public String reason;
        public String status; // PENDING, ACCEPTED, REJECTED
        public String createdAt;
        
        public AppointmentRequest(String id, String patientId, String patientName,
                                 String doctorId, String date, String time,
                                 String reason, String status) {
            this.id = id;
            this.patientId = patientId;
            this.patientName = patientName;
            this.doctorId = doctorId;
            this.date = date;
            this.time = time;
            this.reason = reason;
            this.status = status;
            this.createdAt = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        }
    }
    
    public static class Appointment {
        public String id;
        public String patientId;
        public String patientName;
        public String doctorId;
        public String date;
        public String time;
        public String reason;
        public String status; // SCHEDULED, COMPLETED, CANCELLED
        public String confirmedAt;
        
        public Appointment(String id, String patientId, String patientName,
                          String doctorId, String date, String time,
                          String reason, String status) {
            this.id = id;
            this.patientId = patientId;
            this.patientName = patientName;
            this.doctorId = doctorId;
            this.date = date;
            this.time = time;
            this.reason = reason;
            this.status = status;
            this.confirmedAt = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        }
    }
}
