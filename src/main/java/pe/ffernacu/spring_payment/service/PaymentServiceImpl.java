package pe.ffernacu.spring_payment.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pe.ffernacu.spring_payment.client.IBashClient;
import pe.ffernacu.spring_payment.dto.request.BashRequestDTO;
import pe.ffernacu.spring_payment.dto.request.PaymentRequestDTO;
import pe.ffernacu.spring_payment.dto.response.BashPaymentResponseDTO;
import pe.ffernacu.spring_payment.dto.response.BashResponseDTO;
import pe.ffernacu.spring_payment.dto.response.PaymentResponseDTO;
import pe.ffernacu.spring_payment.mapper.IPaymentMapper;
import pe.ffernacu.spring_payment.repository.IPaymentRepository;
import reactor.core.publisher.Mono;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements IPaymentService{

    private final IPaymentRepository iPaymentRepository;
    private final IBashClient iBashClient;
    private final IPaymentMapper iPaymentMapper;

    @Override
    public Mono<PaymentResponseDTO> save(PaymentRequestDTO requestDTO) {
        return iBashClient.findById(requestDTO.operationNumber())
                .switchIfEmpty(iBashClient.save(createBashRequestDTO(requestDTO.operationNumber())))
                .flatMap(bashResponseDTO -> {
                    iBashClient.save(updateBashRequestDTO(bashResponseDTO, requestDTO));
                    return iPaymentRepository.save(iPaymentMapper.mapToModel(requestDTO));
                })
                .map(iPaymentMapper::mapToResponse);
    }

    @Override
    public Mono<BashPaymentResponseDTO> findByOperationNumber(String operationNumber) {
        return getBashPaymentResponseDTOForm2(operationNumber);
    }

    private Mono<BashPaymentResponseDTO> getBashPaymentResponseDTOForm2(String operationNumber) {

        Mono<BashResponseDTO> bashDetailsMono = iBashClient.findById(operationNumber);
        Mono<List<PaymentResponseDTO>> paymentsListMono = bashDetailsMono
                .flatMapMany(bash -> iPaymentRepository.findAllByOperationNumber(bash.getOperationNumber()))
                .map(iPaymentMapper::mapToResponse)
                .collectList();

        return bashDetailsMono.zipWith(paymentsListMono, PaymentServiceImpl::getBashPaymentResponseDTO);
    }

    private static BashPaymentResponseDTO getBashPaymentResponseDTO(BashResponseDTO bashDTO, List<PaymentResponseDTO> paymentsList) {
        BashPaymentResponseDTO bashPaymentResponseDTO = new BashPaymentResponseDTO();
        bashPaymentResponseDTO.setBash(bashDTO);
        bashPaymentResponseDTO.setPayments(paymentsList);
        return bashPaymentResponseDTO;
    }

    private Mono<BashPaymentResponseDTO> getBashPaymentResponseDTOForm1(String operationNumber) {

        BashPaymentResponseDTO bashPaymentResponseDTO = new BashPaymentResponseDTO();
        return iBashClient.findById(operationNumber)
                .map(bashResponseDTO -> {
                    bashPaymentResponseDTO.setBash(bashResponseDTO);
                    return bashResponseDTO;
                })
                .flatMap(e ->
                        iPaymentRepository.findAllByOperationNumber(e.getOperationNumber())
                                .map(iPaymentMapper::mapToResponse).collectList()
                                .map(paymentResponseDTOList -> {
                                    bashPaymentResponseDTO.setPayments(paymentResponseDTOList);
                                    return paymentResponseDTOList;
                                })
                )
                .flatMap(element -> Mono.just(bashPaymentResponseDTO));
    }

    private static BashRequestDTO createBashRequestDTO(String operationNumber){
        return new BashRequestDTO(operationNumber, 0,0.0);
    }

    private static BashRequestDTO updateBashRequestDTO(BashResponseDTO bashResponseDTO, PaymentRequestDTO paymentRequestDTO) {
        return new BashRequestDTO(
                bashResponseDTO.getOperationNumber(),
                bashResponseDTO.getQuantity() + 1,
                bashResponseDTO.getAmount() + calculateAmount(paymentRequestDTO)
        );
    }

    private static double calculateAmount(PaymentRequestDTO requestDTO) {
        double subtotal = requestDTO.quantity() * requestDTO.price();
        return subtotal - (subtotal * requestDTO.discount() / 100);
    }

}
