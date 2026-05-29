package ra.edu.ptit_cntt2_it211_hackathon.service;

import org.springframework.data.domain.Page;
import ra.edu.ptit_cntt2_it211_hackathon.model.dto.request.PatientRequestDTO;
import ra.edu.ptit_cntt2_it211_hackathon.model.dto.response.PatientResponseDTO;

public interface PatientService {
    Page<PatientResponseDTO> getPatients(Integer page, Integer pageSize, String keyword);
    PatientResponseDTO insertPatient(PatientRequestDTO patientRequestDTO);
    PatientResponseDTO putPatient(PatientRequestDTO patientRequestDTO, Long patientId);
    PatientResponseDTO patchPatient(PatientRequestDTO patientRequestDTO, Long patientId);
    void deletePatient(Long patientId);
}
