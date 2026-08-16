package creditaccount.controller;


import creditaccount.dto.AccountDTO;
import creditaccount.model.Account;
import creditaccount.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
@RequestMapping("/account")
public class AccountController {

    private final AccountService accountService;


    @PostMapping("/saveAccount")
    public Account saveAccount(@RequestBody AccountDTO accountDTO) {
        return accountService.saveAccount(accountDTO);
    }
}
