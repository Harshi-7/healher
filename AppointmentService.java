package com.healher.api.appointment;

import com.healher.api.common.ResourceNotFoundException;
import com.healher.api.doctor.Doctor;
import com.healher.api.doctor.DoctorService;
import com.healher.api.user.User;
import com.healher.api.user.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final UserService userService;
    private final DoctorService doctorService;

    public AppointmentService(AppointmentRepository appointmentRepository, UserService userService,
                              DoctorService doctorService) {
        this.appointmentRepository = appointmentRepository;
        this.userService = userService;
        this.doctorService = doctorService;
    }

    public AppointmentResponse create(AppointmentRequest request) {
        User user = userService.findEntity(request.userId());
        Doctor doctor = doctorService.findEntity(request.doctorId());
        if (!doctor.isAvailable()) {
            throw new IllegalStateException("Doctor is currently unavailable for appointments.");
        }
        boolean alreadyBooked = appointmentRepository.existsByDoctorIdAndAppointmentTimeAndStatusNot(
                doctor.getId(), request.appointmentTime(), AppointmentStatus.CANCELLED);
        if (alreadyBooked) {
            throw new IllegalStateException("Doctor already has an appointment at this time.");
        }

        Appointment appointment = new Appointment();
        appointment.setUser(user);
        appointment.setDoctor(doctor);
        appointment.setAppointmentTime(request.appointmentTime());
        appointment.setReason(request.reason());
        return AppointmentResponse.from(appointmentRepository.save(appointment));
    }

    @Transactional(readOnly = true)
    public List<AppointmentResponse> findAll() {
        return appointmentRepository.findAll().stream().map(AppointmentResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public Appointment findEntity(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with id " + id));
    }

    @Transactional(readOnly = true)
    public AppointmentResponse findById(Long id) {
        return AppointmentResponse.from(findEntity(id));
    }

    @Transactional(readOnly = true)
    public List<AppointmentResponse> findByUser(Long userId) {
        userService.findEntity(userId);
        return appointmentRepository.findByUserIdOrderByAppointmentTimeDesc(userId)
                .stream().map(AppointmentResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public List<AppointmentResponse> findByDoctor(Long doctorId) {
        doctorService.findEntity(doctorId);
        return appointmentRepository.findByDoctorIdOrderByAppointmentTimeDesc(doctorId)
                .stream().map(AppointmentResponse::from).toList();
    }

    public AppointmentResponse updateStatus(Long id, AppointmentStatus status) {
        Appointment appointment = findEntity(id);
        appointment.setStatus(status);
        return AppointmentResponse.from(appointment);
    }

    public void cancel(Long id) {
        Appointment appointment = findEntity(id);
        appointment.setStatus(AppointmentStatus.CANCELLED);
    }
}
