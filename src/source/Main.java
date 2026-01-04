package source;

import models.Employee;
import models.Person;
import models.Student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Person> people = new ArrayList<>();

        people.add(new Employee("Jone", "Jones", "Developer", 25000.00));
        people.add(new Employee("Islam", "Makhachev", "Manager", 50000.00));
        people.add(new Student("Mike", "Tyson", 2.2));
        people.add(new Student("Steve", "Jobs", 3.9));

        Collections.sort(people);

        printData(people);
    }

    public static void printData(Iterable<Person> people) {
        for (Person person : people) {
            System.out.println(person.toString() + " earns " + String.format("%.2f", person.getPaymentAmount()) + " tenge");
        }
    }
}