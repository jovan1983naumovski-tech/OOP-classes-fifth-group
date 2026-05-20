package wrapperclassesandcolections;

import org.junit.Test;

import java.util.ArrayList;

public class ArrayListExample {
    @Test
    public void arrayListTest() {
        ArrayList<String> programingLanguages = new ArrayList<>();
        programingLanguages.add("Java");
        programingLanguages.add("Pyton");
        programingLanguages.add("C++");

        for (int i = 0; i < programingLanguages.size(); i++) {
            System.out.println(programingLanguages.get(i));
        }
        System.out.println("-------------------------------------------");

        programingLanguages.add(1,"JavaScript");

        for (int i = 0; i < programingLanguages.size(); i++) {
            System.out.println(programingLanguages.get(i));
        }

    }
}

