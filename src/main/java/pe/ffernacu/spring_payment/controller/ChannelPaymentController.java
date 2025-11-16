package pe.ffernacu.spring_payment.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.web.bind.annotation.*;
import pe.ffernacu.spring_payment.dto.request.PaymentRequestDTO;
import pe.ffernacu.spring_payment.dto.response.BashPaymentResponseDTO;
import pe.ffernacu.spring_payment.dto.response.PaymentResponseDTO;
import pe.ffernacu.spring_payment.service.IPaymentService;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/payment")
@RequiredArgsConstructor
public class ChannelPaymentController {
    private final IPaymentService iPaymentService;

    @PostMapping("/save")
    public ResponseEntity<Mono<PaymentResponseDTO>> save(@RequestBody PaymentRequestDTO requestDTO, ServerHttpRequest serverRequest){
        var result = iPaymentService.save(requestDTO);
        return ResponseEntity.created(serverRequest.getURI()).body(result);
    }

    @GetMapping("/find/{operationNumber}")
    public ResponseEntity<Mono<BashPaymentResponseDTO>> findByOperationNumber(@PathVariable String operationNumber){
        var result = iPaymentService.findByOperationNumber(operationNumber);
        return ResponseEntity.ok(result);
    }
}
