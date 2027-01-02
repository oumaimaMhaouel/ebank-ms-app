package ma.sid.ebankservice;

import lombok.extern.slf4j.Slf4j;
import ma.sid.ebankservice.entities.BankAccount;
import ma.sid.ebankservice.enums.AccountType;
import ma.sid.ebankservice.services.BankAccountService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@Slf4j
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class EbankServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EbankServiceApplication.class, args);
    }


    @Bean
    CommandLineRunner commandLineRunner(BankAccountService bankAccountService) {
        return args -> {
            for (int i = 1; i <= 3; i++) {
                for (int j = 0; j < 5; j++) {
                    BankAccount bankAccount = BankAccount.builder()
                            .currency("MAD")
                            .createdAt(new Date())
                            .type(Math.random() > 0.5 ? AccountType.CURRENT_TYPE : AccountType.SAVINGS_TYPE)
                            .balance(10000 * Math.random() * 60000)
                            .customerId(i)
                            .build();
                    bankAccountService.addAccount(bankAccount);
                    log.info("BankAccount created with id: " + bankAccount.getId());
                }
            }
        };


    }
}
