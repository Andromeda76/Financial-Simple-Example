package creditaccount.service;


import creditaccount.model.Person;
import creditaccount.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class PersonService {

    private final PersonRepository personRepository;

    public Person savePerson(Person person){
        return personRepository.save(person);
    }

}
