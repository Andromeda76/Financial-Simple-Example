package creditaccount.dto.view;


import creditaccount.dto.AccountDTO;
import creditaccount.model.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface AccountMapper {

    @Mapping(source = "personId", target = "person.id")
    Account dtoToEntity(AccountDTO accountDTO);
}
