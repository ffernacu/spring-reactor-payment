package pe.ffernacu.spring_payment.dto.request;

public record BashRequestDTO(
        String operationNumber,
        Integer quantity,
        Double amount)
{}
