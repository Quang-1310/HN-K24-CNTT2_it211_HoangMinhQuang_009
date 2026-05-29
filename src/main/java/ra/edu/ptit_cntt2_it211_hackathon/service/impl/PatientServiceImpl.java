package ra.edu.ptit_cntt2_it211_hackathon.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it211_hackathon.exception.ResourceNotFoundException;
import ra.edu.ptit_cntt2_it211_hackathon.model.dto.request.PatientRequestDTO;
import ra.edu.ptit_cntt2_it211_hackathon.model.dto.response.PatientResponseDTO;
import ra.edu.ptit_cntt2_it211_hackathon.model.entity.Patient;
import ra.edu.ptit_cntt2_it211_hackathon.model.entity.Status;
import ra.edu.ptit_cntt2_it211_hackathon.repository.PatientRepository;
import ra.edu.ptit_cntt2_it211_hackathon.service.PatientService;

import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {
    private final PatientRepository patientRepository;

    @Override
    public Page<PatientResponseDTO> getPatients(Integer page, Integer pageSize, String keyword) {
        Pageable pageable = PageRequest.of(page, pageSize);
        return patientRepository.findByKeyword(keyword, pageable).map(this::mapResponseDTO);
    }

    @Override
    public PatientResponseDTO insertPatient(PatientRequestDTO patientRequestDTO) {
        Patient patient = new Patient();
        patient.setFullName(patientRequestDTO.getFullName());
        patient.setDisease(patientRequestDTO.getDisease());
        patient.setTreatmentFee(patientRequestDTO.getTreatmentFee());
        patient.setStatus(Status.ADMITTED);
        patient.setIsDeleted(false);

        Patient saved = patientRepository.save(patient);
        return mapResponseDTO(saved);
    }

    @Override
    public PatientResponseDTO putPatient(PatientRequestDTO patientRequestDTO, Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow(() -> new NoSuchElementException("Không tìm thấy bệnh nhân có ID: " + patientId));
        patient.setFullName(patientRequestDTO.getFullName());
        patient.setDisease(patientRequestDTO.getDisease());
        patient.setTreatmentFee(patientRequestDTO.getTreatmentFee());
        patient.setStatus(patientRequestDTO.getStatus());

        Patient saved = patientRepository.save(patient);
        return mapResponseDTO(saved);
    }

    @Override
    public PatientResponseDTO patchPatient(PatientRequestDTO patientRequestDTO, Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy bệnh nhân có ID: " + patientId));
        if (patientRequestDTO.getFullName() != null && !patientRequestDTO.getFullName().isBlank()) {
            patient.setFullName(patientRequestDTO.getFullName());
        }
        if (patientRequestDTO.getDisease() != null && !patientRequestDTO.getDisease().isBlank()) {
            patient.setDisease(patientRequestDTO.getDisease());
        }
        if (patientRequestDTO.getTreatmentFee() != null) {
            if (patientRequestDTO.getTreatmentFee() <= 0) throw new IllegalArgumentException("Chi phí điều trị lớn hơn 0");
            patient.setTreatmentFee(patientRequestDTO.getTreatmentFee());
        }
        if (patientRequestDTO.getStatus() != null) {
            patient.setStatus(patientRequestDTO.getStatus());
        }

        return mapResponseDTO(patientRepository.save(patient));
    }

    @Override
    public void deletePatient(Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy bệnh nhân có ID: " + patientId));
        patient.setIsDeleted(true);
        patientRepository.save(patient);
    }


    private PatientResponseDTO mapResponseDTO(Patient patient){
        PatientResponseDTO patientResponseDTO = new PatientResponseDTO();
        patientResponseDTO.setId(patient.getId());
        patientResponseDTO.setFullName(patient.getFullName());
        patientResponseDTO.setDisease(patient.getDisease());
        patientResponseDTO.setTreatmentFee(patient.getTreatmentFee());
        patientResponseDTO.setStatus(patient.getStatus());
        patientResponseDTO.setIsDeleted(patient.getIsDeleted());

        return patientResponseDTO;
    }
}
