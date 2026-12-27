package ma.sid.ebankservice.services;

import ma.sid.ebankservice.dtos.BankAccountRequestDTO;
import ma.sid.ebankservice.dtos.BankAccountResponseDTO;
import ma.sid.ebankservice.entities.BankAccount;

import java.util.List;

public interface BankAccountService {
    BankAccount addAccount(BankAccount bankAccountDTO);
    List<BankAccountResponseDTO> getAllAccounts();
    BankAccountResponseDTO getAccountById(String id);
    BankAccountResponseDTO updateAccount(String id, BankAccountRequestDTO bankAccountDTO);
    void deleteAccount(String id);

}
