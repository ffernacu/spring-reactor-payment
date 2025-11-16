package pe.ffernacu.spring_payment.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("payment")
public class Payment{
    @Id
    private Integer id;
    private String operationNumber;
    private String concept;
    private Double price;
    private Integer quantity;
    private Double discount;
}
