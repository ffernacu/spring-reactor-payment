package pe.ffernacu.spring_payment.dto.response;
import lombok.Data;

import java.util.List;

@Data
public class BashPaymentResponseDTO{
    private BashResponseDTO bash;
    private List<PaymentResponseDTO> payments;
}


