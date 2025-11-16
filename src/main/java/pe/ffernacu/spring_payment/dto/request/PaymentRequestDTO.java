package pe.ffernacu.spring_payment.dto.request;

public record PaymentRequestDTO(
        String operationNumber,
        String concept,
        Double price,
        Integer quantity,
        Double discount)
{}
