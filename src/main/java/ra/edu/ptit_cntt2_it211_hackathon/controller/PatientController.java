package ra.edu.ptit_cntt2_it211_hackathon.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.ptit_cntt2_it211_hackathon.model.dto.request.PatientRequestDTO;
import ra.edu.ptit_cntt2_it211_hackathon.model.dto.response.ApiDataResponse;
import ra.edu.ptit_cntt2_it211_hackathon.model.dto.response.PatientResponseDTO;
import ra.edu.ptit_cntt2_it211_hackathon.service.PatientService;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/patients")
public class PatientController {
    private final PatientService patientService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<Page<PatientResponseDTO>>> getPatients(@RequestParam(defaultValue = "1") Integer page,
                                                                                 @RequestParam(defaultValue = "2") Integer pageSize,
                                                                                 @RequestParam(value = "keyword", required = false) String keyword){

        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy danh sách bệnh nhân thành công",
                patientService.getPatients(page, pageSize, keyword),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<PatientResponseDTO>> insertPatient(@Valid @RequestBody PatientRequestDTO patientRequestDTO){
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Thêm mới bệnh nhân thành công",
                patientService.insertPatient(patientRequestDTO),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{patientId}")
    public ResponseEntity<ApiDataResponse<PatientResponseDTO>> putPatient(@Valid @RequestBody PatientRequestDTO patientRequestDTO, @PathVariable Long patientId){
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Cập nhật toàn bộ thông tin bệnh nhân thành công",
                patientService.putPatient(patientRequestDTO, patientId),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PatchMapping("/{patientId}")
    public ResponseEntity<ApiDataResponse<PatientResponseDTO>> patchPatient(@RequestBody PatientRequestDTO patientRequestDTO, @PathVariable Long patientId){
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Cập nhật 1 phần thông tin bệnh nhân thành công",
                patientService.patchPatient(patientRequestDTO, patientId),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @DeleteMapping("/{patientId}")
    public ResponseEntity<ApiDataResponse<PatientResponseDTO>> deletePatient(@PathVariable Long patientId){
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Xoá bệnh nhân thành công",
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}
