package com.healher.api.doctor;

import com.healher.api.common.ResourceNotFoundException;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public DoctorResponse create(DoctorRequest request) {
        Doctor doctor = new Doctor();
        apply(doctor, request);
        return DoctorResponse.from(doctorRepository.save(doctor));
    }

    @Transactional(readOnly = true)
    public List<DoctorResponse> search(String specialization, String city, BigDecimal maxFee, Boolean available) {
        Specification<Doctor> specification = Specification.where(null);
        if (specialization != null && !specialization.isBlank()) {
            specification = specification.and((root, query, builder) ->
                    builder.like(builder.lower(root.get("specialization")), "%" + specialization.toLowerCase() + "%"));
        }
        if (city != null && !city.isBlank()) {
            specification = specification.and((root, query, builder) ->
                    builder.equal(builder.lower(root.get("city")), city.toLowerCase()));
        }
        if (maxFee != null) {
            specification = specification.and((root, query, builder) ->
                    builder.lessThanOrEqualTo(root.get("consultationFee"), maxFee));
        }
        if (available != null) {
            specification = specification.and((root, query, builder) ->
                    builder.equal(root.get("available"), available));
        }
        return doctorRepository.findAll(specification).stream().map(DoctorResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public Doctor findEntity(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id " + id));
    }

    @Transactional(readOnly = true)
    public DoctorResponse findById(Long id) {
        return DoctorResponse.from(findEntity(id));
    }

    public DoctorResponse update(Long id, DoctorRequest request) {
        Doctor doctor = findEntity(id);
        apply(doctor, request);
        return DoctorResponse.from(doctor);
    }

    public DoctorResponse updateAvailability(Long id, boolean available) {
        Doctor doctor = findEntity(id);
        doctor.setAvailable(available);
        return DoctorResponse.from(doctor);
    }

    public void delete(Long id) {
        Doctor doctor = findEntity(id);
        doctorRepository.delete(doctor);
    }

    private void apply(Doctor doctor, DoctorRequest request) {
        doctor.setFullName(request.fullName());
        doctor.setEmail(request.email());
        doctor.setPhone(request.phone());
        doctor.setSpecialization(request.specialization());
        doctor.setCity(request.city());
        doctor.setConsultationFee(request.consultationFee());
        doctor.setFreeConsultationAvailable(request.freeConsultationAvailable());
        doctor.setAvailable(request.available());
        doctor.setBio(request.bio());
    }
}
