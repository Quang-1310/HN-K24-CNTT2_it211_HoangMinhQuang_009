package ra.edu.ptit_cntt2_it211_hackathon.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse {
    private Boolean status;
    private String message;
    private LocalDateTime localDateTime;
    private Map<String, String> errors;

    public ErrorResponse(Boolean status, String message){
        this.status = status;
        this.message = message;
        this.localDateTime = LocalDateTime.now();
    }

    public ErrorResponse(Boolean status, String message, Map<String, String> errors){
        this.status = status;
        this.message = message;
        this.localDateTime = LocalDateTime.now();
        this.errors = errors;
    }
}
