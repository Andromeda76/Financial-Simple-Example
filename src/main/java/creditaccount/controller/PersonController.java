package creditaccount.controller;


import creditaccount.model.Person;
import creditaccount.service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
@RequestMapping("/person")
public class PersonController {

    private final PersonService personService;


    @PostMapping("/save")
    public Person savePerson(@RequestBody Person person) {
        return personService.savePerson(person);
    }


}
