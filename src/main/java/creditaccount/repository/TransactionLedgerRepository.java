package creditaccount.repository;

import creditaccount.model.TransactionLedger;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.Optional;



public interface TransactionLedgerRepository extends JpaRepository<TransactionLedger,Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<TransactionLedger> findByTransactionNaturalId(String transactionNaturalId);

}
