package creditaccount.dto;


import creditaccount.model.enumeration.Type;
import lombok.NonNull;

import java.math.BigDecimal;

public record AccountDTO(@NonNull BigDecimal balance,@NonNull Long personId,@NonNull String accountNaturalId,@NonNull Type type,@NonNull Integer version) {

}
