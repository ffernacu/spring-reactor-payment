package pe.ffernacu.spring_payment.client;

import pe.ffernacu.spring_payment.dto.request.BashRequestDTO;
import pe.ffernacu.spring_payment.dto.response.BashResponseDTO;
import reactor.core.publisher.Mono;

public interface IBashClient {
    Mono<BashResponseDTO> save(BashRequestDTO bashRequestDTO);
    Mono<BashResponseDTO> findById(String id);
}
