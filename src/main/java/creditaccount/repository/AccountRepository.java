package creditaccount.repository;

import creditaccount.model.Account;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.Optional;


public interface AccountRepository extends CrudRepository<Account,Long> {


    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
       SELECT account FROM Account account WHERE account.id = :accountId
       """)
    Optional<Account> findAccountForUpdate(@Param("accountId") Long accountId);


    Optional<Account> findByAccountNaturalId(String accountNaturalId);//Needs to make it once

}
