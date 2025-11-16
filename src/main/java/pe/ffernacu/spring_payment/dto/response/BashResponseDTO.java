package pe.ffernacu.spring_payment.dto.response;

import lombok.Data;

@Data
public class BashResponseDTO {
    private Integer bashId;
    private String operationNumber;
    private Integer quantity;
    private Double amount;
}

