package pe.ffernacu.spring_payment.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import pe.ffernacu.spring_payment.dto.request.BashRequestDTO;
import pe.ffernacu.spring_payment.dto.response.BashResponseDTO;
import reactor.core.publisher.Mono;

@Slf4j
@Service
@RequiredArgsConstructor
public class BashClientImpl implements IBashClient {

    private final WebClient webClient;

    @Override
    public Mono<BashResponseDTO> save(BashRequestDTO bashRequestDTO) {
        log.info("call bash api save");
        return webClient.post()
                .uri("/save")
                .bodyValue(bashRequestDTO)
                .retrieve()
                .bodyToMono(BashResponseDTO.class);
    }

    @Override
    public Mono<BashResponseDTO> findById(String operationNumber) {
        log.info("call bash api find");
        return webClient.get()
                .uri("/find/"+ operationNumber)
                .retrieve()
                .bodyToMono(BashResponseDTO.class);
    }
}
