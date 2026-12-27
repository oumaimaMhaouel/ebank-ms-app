package ma.sid.ebankservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.sid.ebankservice.enums.AccountType;
import ma.sid.ebankservice.model.Customer;

@Data @Builder
@AllArgsConstructor
@NoArgsConstructor
public class BankAccountRequestDTO {
    private Double balance;
    private String currency;
    private AccountType type;
    private Customer customerId;
}
