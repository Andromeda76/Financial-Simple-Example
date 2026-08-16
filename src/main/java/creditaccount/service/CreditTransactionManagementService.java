package creditaccount.service;


import creditaccount.dto.CreatTransactionDTO;
import creditaccount.model.Account;
import creditaccount.model.TransactionLedger;
import creditaccount.model.enumeration.TransactionState;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class CreditTransactionManagementService {

    private final AccountService accountService;
    private final TransactionLedgerService transactionLedgerService;


    @Transactional(rollbackFor = RuntimeException.class)
    public TransactionLedger creatTransaction(CreatTransactionDTO creatTransactionDTO) {
        TransactionLedger transactionLedger;
        Account sourceAccount = accountService.findAccountByNationalId(creatTransactionDTO.sourceAccountId());
        if (sourceAccount.getBalance().compareTo(creatTransactionDTO.amount()) >= 0) {

            Account targetAccount = accountService.findAccountByNationalId(creatTransactionDTO.targetAccountId());
            transactionLedger = saveTransactionNaturalId(sourceAccount, targetAccount, creatTransactionDTO.amount());
        }else {
            throw new RuntimeException("Insufficient balance");
        }
        return transactionLedger;
    }


    @Transactional(rollbackFor = RuntimeException.class)
    public TransactionLedger transferAmount(String transactionId) {
        TransactionLedger transactionLedger = transactionLedgerService.findTransactionByNaturalId(transactionId);

        if (transactionLedger.getState().equals(TransactionState.STARTED)) {

            Account sourceAccount = accountService.findAccountToUpdateBalance(transactionLedger.getSource().getId());
            if (sourceAccount.getBalance().compareTo(transactionLedger.getAmount()) >= 0) {

                sourceAccount.setBalance(sourceAccount.getBalance().subtract(transactionLedger.getAmount()));

                transactionLedger.getTarget().setBalance(
                                transactionLedger.getTarget().getBalance().add(transactionLedger.getAmount()));
                transactionLedger.setState(TransactionState.DONE);

            }else  {
                transactionLedger.setState(TransactionState.FAILED);
            }
        }else {
            throw new RuntimeException("Transaction is not in started state");
        }
        return transactionLedger;
    }


    private TransactionLedger saveTransactionNaturalId(Account sourceAccount, Account targetAccount, BigDecimal amount) {
        TransactionLedger transactionLedger = new TransactionLedger();
        transactionLedger.setTransactionNaturalId(UUID.randomUUID().toString());
        transactionLedger.setState(TransactionState.STARTED);
        transactionLedger.setSource(sourceAccount);
        transactionLedger.setTarget(targetAccount);
        transactionLedger.setAmount(amount);
        return transactionLedgerService.saveTransactionLedger(transactionLedger);
    }

}
