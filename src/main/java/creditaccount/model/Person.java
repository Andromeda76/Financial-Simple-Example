package creditaccount.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter
@Setter
@Table(name = "Person", schema = "db_owner")
public class Person extends AbstractEntity {


    @Column(name = "firstname", nullable = false, updatable = false)
    private String firstname;

    @Column(name = "lastName", nullable = false, updatable = false)
    private String lastName;

    @Column(name = "nationalId", unique = true, nullable = false, updatable = false)
    private String nationalId;
}
