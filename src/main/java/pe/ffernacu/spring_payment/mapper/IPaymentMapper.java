package pe.ffernacu.spring_payment.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.ffernacu.spring_payment.dto.request.PaymentRequestDTO;
import pe.ffernacu.spring_payment.dto.response.PaymentResponseDTO;
import pe.ffernacu.spring_payment.model.Payment;

@Mapper
public interface IPaymentMapper {

    @Mapping(target = "paymentId", source = "id")
    PaymentResponseDTO mapToResponse(Payment payment);

    Payment mapToModel(PaymentRequestDTO paymentRequestDTO);
}
