package creditaccount.model;


import creditaccount.model.enumeration.TransactionState;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.sql.Date;


@Entity
@Getter
@Setter
@Table(name = "TransactionLedger", schema = "db_owner")
public class TransactionLedger extends AbstractEntity {

    @Column(name = "TransactionNaturalId", nullable = false, updatable = false)
    private String transactionNaturalId;

    @Column(name = "Amount", nullable = false)
    private BigDecimal amount;


    @Fetch(FetchMode.JOIN)
    @ManyToOne(cascade = CascadeType.MERGE, fetch = FetchType.EAGER)
    @JoinColumn(name = "target_id", nullable = false, updatable = false)
    private Account target;


    @ManyToOne(cascade = CascadeType.MERGE, fetch = FetchType.LAZY)
    @JoinColumn(name = "source_id", nullable = false, updatable = false)
    private Account source;


    @Enumerated(EnumType.STRING)
    private TransactionState state;

    @CreationTimestamp
    @Column(name = "CreatedAt")
    private Date createdAt;


    @UpdateTimestamp
    @Column(name = "updatedAt")
    private Date updatedAt;

    @Version
    @Column(name = "version")
    private Integer version;
}

