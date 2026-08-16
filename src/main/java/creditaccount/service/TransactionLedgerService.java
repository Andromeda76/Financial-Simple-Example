package creditaccount.service;


import creditaccount.model.TransactionLedger;
import creditaccount.repository.TransactionLedgerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class TransactionLedgerService {


    private final TransactionLedgerRepository transactionLedgerRepository;


    public TransactionLedger saveTransactionLedger(TransactionLedger transactionLedger) {
        return transactionLedgerRepository.save(transactionLedger);
    }


    public TransactionLedger findTransactionByNaturalId(String transactionNaturalId) {
        return transactionLedgerRepository.findByTransactionNaturalId(transactionNaturalId).
                    orElseThrow(() -> new RuntimeException("Natural id not found"));
    }



}


