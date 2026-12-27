package ma.sid.ebankservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.sid.ebankservice.enums.AccountType;
import ma.sid.ebankservice.model.Customer;

import java.util.Date;
@Data  @Builder
@AllArgsConstructor @NoArgsConstructor
public class BankAccountResponseDTO {

    private String id;
    private Date createdAt;
    private double balance;
    private String currency;
    private AccountType type;
    private long customerId;
    private Customer customer;
}
