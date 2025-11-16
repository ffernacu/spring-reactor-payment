package pe.ffernacu.spring_payment.service;

import pe.ffernacu.spring_payment.dto.request.PaymentRequestDTO;
import pe.ffernacu.spring_payment.dto.response.BashPaymentResponseDTO;
import pe.ffernacu.spring_payment.dto.response.PaymentResponseDTO;
import reactor.core.publisher.Mono;

public interface IPaymentService {

    Mono<PaymentResponseDTO> save(PaymentRequestDTO paymentRequestDTO);
    Mono<BashPaymentResponseDTO> findByOperationNumber(String operationNumber);
}
