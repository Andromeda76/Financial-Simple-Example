package creditaccount.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import java.math.BigDecimal;
import lombok.NonNull;



public record CreatTransactionDTO(@NonNull String sourceAccountId,@NonNull String targetAccountId,
                                  @NonNull @DecimalMin(value = "0.01") @Digits(integer = 15, fraction = 2) BigDecimal amount) {
}
