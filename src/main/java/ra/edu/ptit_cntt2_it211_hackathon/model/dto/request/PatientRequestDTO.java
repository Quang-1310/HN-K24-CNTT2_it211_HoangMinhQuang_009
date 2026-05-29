package ra.edu.ptit_cntt2_it211_hackathon.model.dto.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ra.edu.ptit_cntt2_it211_hackathon.model.entity.Status;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PatientRequestDTO {

    @NotBlank(message = "Tên không được trống")
    private String fullName;

    @NotBlank(message = "Bệnh lý/ Chuẩn đoán không được trống")
    private String disease;

    @NotNull(message = "Chi phí điều trị không được trống")
    @Min(value = 1, message = "Chi phí điều trị phải > 0")
    private Double treatmentFee;

    private Status status;
}
