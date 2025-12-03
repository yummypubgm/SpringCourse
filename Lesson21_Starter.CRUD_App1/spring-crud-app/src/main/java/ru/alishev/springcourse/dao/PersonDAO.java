package ru.alishev.springcourse.dao;

import org.springframework.stereotype.Component;
import ru.alishev.springcourse.models.Person;

import java.util.ArrayList;
import java.util.List;

@Component
public class PersonDAO {
    private List<Person> people;
    private static int PEOPLE_COUNT = 0;

    {
        people = new ArrayList<>();

        people.add(new Person(++PEOPLE_COUNT,"Adil",24,"snklv001@gmail.com"));
        people.add(new Person(++PEOPLE_COUNT,"Bob",34,"bob@alist.ru"));
        people.add(new Person(++PEOPLE_COUNT,"Carl",69,"carl@bk.ru"));
        people.add(new Person(++PEOPLE_COUNT,"Dave",42,"dave42@apple.com"));

    }

    public List<Person> index() {
        return people;
    }

    public Person show(int id){
        return people.stream().filter(person -> person.getId() == id).findAny().orElse(null);
    }

    public void save(Person person){
        person.setId(++PEOPLE_COUNT);
        people.add(person);
    }

    public void update(int id, Person updatedPerson){
        Person personToBeUpdated = show(id);
        personToBeUpdated.setName(updatedPerson.getName());
        personToBeUpdated.setEmail(updatedPerson.getEmail());
        personToBeUpdated.setAge(updatedPerson.getAge());
    }

    public void delete(int id){
        people.removeIf(p -> p.getId() == id);
    }

}
