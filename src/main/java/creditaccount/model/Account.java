package creditaccount.model;


import creditaccount.model.enumeration.Type;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import java.math.BigDecimal;


@Setter
@Getter
@Entity
@Table(name = "Account", schema = "db_owner")
public class Account extends AbstractEntity {

    @Column(name = "Balance")
    private BigDecimal balance;


    @Column(name = "AccountNaturalId", nullable = false, updatable = false, unique = true)
    private String accountNaturalId;


    @Fetch(FetchMode.SELECT)
    @ManyToOne(cascade = CascadeType.MERGE, fetch = FetchType.EAGER)
    @JoinColumn(name = "person_id", nullable = false)
    private Person person;

    @Column(name = "type")
    @Enumerated(EnumType.STRING)
    private Type type;

    @Version
    @Column(name = "version")
    private Integer version;

}
