package creditaccount.controller;


import creditaccount.dto.CreatTransactionDTO;
import creditaccount.model.TransactionLedger;
import creditaccount.service.CreditTransactionManagementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
@RequestMapping("/transactionManagement")
public class TransactionLedgerController {


    private final CreditTransactionManagementService transactionManagementService;


    @PostMapping("/createTransaction")
    public TransactionLedger createTransaction(@RequestBody @Valid CreatTransactionDTO creatTransactionDTO) {
        return transactionManagementService.creatTransaction(creatTransactionDTO);
    }

    @PostMapping("/transferAmount")
    public TransactionLedger transferAmount(@RequestBody String transactionId) {
        return transactionManagementService.transferAmount(transactionId);
    }

}
