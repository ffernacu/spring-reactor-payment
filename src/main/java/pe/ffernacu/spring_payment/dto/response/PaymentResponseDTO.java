package pe.ffernacu.spring_payment.dto.response;

import lombok.Data;

@Data
public class PaymentResponseDTO {
    private Integer paymentId;
    private String concept;
    private Double price;
    private Integer quantity;
    private Double discount;
}
