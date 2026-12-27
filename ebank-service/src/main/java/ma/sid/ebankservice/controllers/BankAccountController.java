package ma.sid.ebankservice.controllers;

import lombok.AllArgsConstructor;
import ma.sid.ebankservice.dtos.BankAccountRequestDTO;
import ma.sid.ebankservice.dtos.BankAccountResponseDTO;
import ma.sid.ebankservice.entities.BankAccount;
import ma.sid.ebankservice.services.BankAccountService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bankAccounts")
@AllArgsConstructor
public class BankAccountController {
    private final BankAccountService bankAccountService;


    @GetMapping
    public List<BankAccountResponseDTO> getAllBankAccounts() {
        return bankAccountService.getAllAccounts();
    }

    @GetMapping("/{id}")
    public BankAccountResponseDTO getBankAccountById(@PathVariable String id) {
        return bankAccountService.getAccountById(id);
    }

    @PostMapping
    public BankAccount saveBankAccount(@RequestBody BankAccount bankAccountRequestDTO) {
        return bankAccountService.addAccount(bankAccountRequestDTO);
    }

    @PutMapping("/{id}")
    public BankAccountResponseDTO updateBankAccount(@PathVariable String id, @RequestBody BankAccountRequestDTO bankAccountRequestDTO) {
        return bankAccountService.updateAccount(id, bankAccountRequestDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteBankAccount(@PathVariable String id) {
        bankAccountService.deleteAccount(id);
    }

}
