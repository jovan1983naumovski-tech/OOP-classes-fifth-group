package exceptions;

import org.junit.Test;

import static org.junit.Assert.assertNotNull;

public class Exceptions {

    @Test(expected = NullPointerException.class)
    public void nullPointerExeption() {
        Integer age = null;

        String ageAsString = age.toString();

        System.out.println(ageAsString);
        assertNotNull(ageAsString);
    }

    @Test
    public void nullPointerExeptionHandled() {
        Integer age = null ;

        String ageAsString;

        try {
            System.out.println("we are in a try block ");
            ageAsString = age.toString();
        } catch (NullPointerException e) {
            System.out.println("we are in a catch block");

            System.out.println( "Exception message"+ e.getMessage());
            System.out.println("Stack trace ->");
            e.printStackTrace();



            age = 0;
            ageAsString = age.toString();
            assertNotNull(ageAsString);
        }

        ageAsString = age.toString();

        System.out.println(ageAsString);
    }

    @Test
    public void outOfBoundsExpetion() {
        String[] daysOfTheWeek = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        try {
            System.out.println(daysOfTheWeek[10 ]);
        }catch (IndexOutOfBoundsException e){
            System.out.println(daysOfTheWeek[daysOfTheWeek.length-1]);
        }

    }
}