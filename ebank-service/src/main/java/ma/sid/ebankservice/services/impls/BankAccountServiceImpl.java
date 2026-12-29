package ma.sid.ebankservice.services.impls;

import lombok.AllArgsConstructor;
import ma.sid.ebankservice.dtos.BankAccountRequestDTO;
import ma.sid.ebankservice.dtos.BankAccountResponseDTO;
import ma.sid.ebankservice.entities.BankAccount;
import ma.sid.ebankservice.feign.CustomerRestClient;
import ma.sid.ebankservice.mappers.AccountMapper;
import ma.sid.ebankservice.model.Customer;
import ma.sid.ebankservice.repositories.BankAccountRepository;
import ma.sid.ebankservice.services.BankAccountService;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class BankAccountServiceImpl implements BankAccountService {

    private final BankAccountRepository bankAccountRepository;
    private final AccountMapper accountMapper;
    private final CustomerRestClient customerRestClient;

    @McpTool(description = "Add a new bank account")
    @Override
    public BankAccount addAccount(@McpToolParam(description = "bank account to save (balance,currency,type,customerId)") BankAccount bankAccount) {
        try {
            Customer customer= customerRestClient.getCustomerById(bankAccount.getCustomerId());
            bankAccount.setCustomer(customer);
            bankAccount.setCreatedAt(new java.util.Date());
            return bankAccountRepository.save(bankAccount);

        }catch (Exception e){
            throw new RuntimeException("Customer not found");
        }

    }
    @McpTool(description = "Get all bank accounts")
    @Override
    public List<BankAccountResponseDTO> getAllAccounts() {
        return bankAccountRepository.findAll().stream()
                .map(accountMapper::fromBankAccount)
                .collect(Collectors.toList());
    }

    @McpTool(description = "Get bank account by id")
    @Override
    public BankAccountResponseDTO getAccountById(@McpToolParam(description = "bank account id") String id) {
        BankAccount bankAccount = bankAccountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(String.format("BankAccount %s not found", id)));
        bankAccount.setCustomer(customerRestClient.getCustomerById(bankAccount.getCustomerId()));
        return accountMapper.fromBankAccount(bankAccount);
    }

    @Override
    public BankAccountResponseDTO updateAccount(String id, BankAccountRequestDTO bankAccountDTO) {
        BankAccount bankAccount = bankAccountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(String.format("BankAccount %s not found", id)));

        if (bankAccountDTO.getBalance() != null) bankAccount.setBalance(bankAccountDTO.getBalance());
        if (bankAccountDTO.getCurrency() != null) bankAccount.setCurrency(bankAccountDTO.getCurrency());
        if (bankAccountDTO.getType() != null) bankAccount.setType(bankAccountDTO.getType());

        BankAccount savedBankAccount = bankAccountRepository.save(bankAccount);
        return accountMapper.fromBankAccount(savedBankAccount);
    }

    @Override
    public void deleteAccount(String id) {
        bankAccountRepository.deleteById(id);
    }



}
