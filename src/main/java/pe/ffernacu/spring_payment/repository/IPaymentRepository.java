package pe.ffernacu.spring_payment.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import pe.ffernacu.spring_payment.model.Payment;
import reactor.core.publisher.Flux;

public interface IPaymentRepository extends ReactiveCrudRepository<Payment, Integer> {
    Flux<Payment> findAllByOperationNumber(String operationNumber);
}
