package oopprinciples;

import person.Person;
import person.Student;
import org.junit.Test;
import static org.junit.Assert.*;

public class PersonStudentTests {

    @Test
    public void testPerson1(){

    }public void testPerson() {
        Person person1 = new Person(25, "Petar", "Petrovski", "male");

        assertEquals(25, person1.getAge());
        assertEquals("Petar", person1.getName());
        assertEquals("Petrovski", person1.getSurname());
        assertEquals("male", person1.getGender());
    }

    @Test
    public void testStudent(){
    }

    public void testStudent1() {
        Student student1 = new Student(20, "Jakov", "Naumovski", "male", 12345);

        assertEquals(20, student1.getAge());
        assertEquals("Jakov", student1.getName());
        assertEquals("Naumovski", student1.getSurname());
        assertEquals("male", student1.getGender());
        assertEquals(12345, student1.getIdNumber());
        System.out.println(student1.getIdNumber());
    }

}