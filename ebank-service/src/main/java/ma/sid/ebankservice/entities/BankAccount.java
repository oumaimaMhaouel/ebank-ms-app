package ma.sid.ebankservice.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.sid.ebankservice.enums.AccountType;
import ma.sid.ebankservice.model.Customer;

import java.util.Date;

@Entity @Data @Builder
@AllArgsConstructor
@NoArgsConstructor
public class BankAccount {
    @Id @GeneratedValue
    private String id;
    private Date createdAt;
    private Double balance;
    private String currency;
    private AccountType type;
    private long customerId;
    @Transient
    private Customer customer;

}
