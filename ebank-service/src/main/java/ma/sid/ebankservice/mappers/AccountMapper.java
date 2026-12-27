package ma.sid.ebankservice.mappers;
import ma.sid.ebankservice.dtos.BankAccountResponseDTO;
import ma.sid.ebankservice.entities.BankAccount;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AccountMapper {
    BankAccountResponseDTO fromBankAccount(BankAccount bankAccount);

}
