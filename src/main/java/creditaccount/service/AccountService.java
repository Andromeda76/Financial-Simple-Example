package creditaccount.service;


import creditaccount.dto.AccountDTO;
import creditaccount.dto.view.AccountMapper;
import creditaccount.model.Account;
import creditaccount.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountMapper accountMapper;
    private final AccountRepository accountRepository;


    public Account saveAccount(AccountDTO accountDTO) {
        return accountRepository.save(accountMapper.dtoToEntity(accountDTO));
    }

    public Account update(Account account) {
        return accountRepository.save(account);
    }


    public Account findAccountByNationalId(String nationalId) {
        return accountRepository.findByAccountNaturalId(nationalId).orElseThrow(() -> new RuntimeException(nationalId));
    }


    public Account findAccountToUpdateBalance(Long nationalId){
        return accountRepository.findAccountForUpdate(nationalId).orElseThrow(() -> new RuntimeException("Account not found"));
    }


}
