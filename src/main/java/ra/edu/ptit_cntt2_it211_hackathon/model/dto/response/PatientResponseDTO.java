package ra.edu.ptit_cntt2_it211_hackathon.model.dto.response;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ra.edu.ptit_cntt2_it211_hackathon.model.entity.Status;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PatientResponseDTO {
    private Long id;

    private String fullName;

    private String disease;

    private Double treatmentFee;

    private Status status;

    private Boolean isDeleted;
}
