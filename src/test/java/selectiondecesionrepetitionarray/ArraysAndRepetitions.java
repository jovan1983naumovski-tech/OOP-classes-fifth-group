package selectiondecesionrepetitionarray;

import org.junit.Test;

import java.util.Arrays;

public class ArraysAndRepetitions {
    @Test
    public void arrayys() {

        int[] arrayIntegers = new int[5];
        arrayIntegers[0] = 900;
        arrayIntegers[1] = 20;
        arrayIntegers[2] = 1000;
        arrayIntegers[3] = 999;
        arrayIntegers[4] = 1;

        int[] numbersForSorting = {5,2,1,4,3};
        char[] charsForSorting ={'c','b','a','e','d'};

        //printing secret element
        System.out.println(" ");
        System.out.println("First number of the integer array -> " + arrayIntegers[0]);
        System.out.println("Second number of the integer array -> " + arrayIntegers[1]);
        System.out.println("Third number of the integer array -> " + arrayIntegers[2]);
        System.out.println("Fourth number of the integer array -> " + arrayIntegers[3]);
        System.out.println("Fifth number of the integer array -> " + arrayIntegers[4]);

        String[] daysOfTheWeek = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        String[]daysOfTheWeekCopy;
        String[] workingDays;
        String[] weekend;
        String[] undefinedArray = new String[7];



        System.out.println("First day of the week -> " + daysOfTheWeek[0]);
        System.out.println("Second day of the week -> " + daysOfTheWeek[1]);
        System.out.println("Third day of the week -> " + daysOfTheWeek[2]);
        System.out.println("Fourth day of the week -> " + daysOfTheWeek[3]);
        System.out.println("Fifth day of the week -> " + daysOfTheWeek[4]);
        System.out.println("Sixth day of the week -> " + daysOfTheWeek[5]);
        System.out.println("Seventh day of the week -> " + daysOfTheWeek[6]);


        //printing whole array with for loop
        for (int i = 0; i < 5; i++) {
            System.out.println("for cycle integer array->" + arrayIntegers[i]);
        }

        for (int i = 0; i < 7; i++) {
            System.out.println("First day of the week -> " + daysOfTheWeek[i]);

        }

        //copy of array
        daysOfTheWeekCopy= Arrays.copyOf(daysOfTheWeek,7);
//        int lenghtOfTheDaysOfTheWeekArray = daysOfTheWeek.length;

        for(int i=0; i < daysOfTheWeek.length; i++){
            System.out.println("Copied day of the week array value ->" +  daysOfTheWeekCopy[i]);
        }

        //copy of range

        workingDays = Arrays.copyOfRange(daysOfTheWeek,0,5);
        weekend= Arrays.copyOfRange(daysOfTheWeek,5,7);

        for(int i= 0; i <  workingDays.length;i++){
            System.out.println("Work day =>"+workingDays[i]);
        }

        for(int i= 0; i <  weekend.length; i++){
            System.out.println("Weekend day =>"+ weekend[i]);
        }

        //fill
        Arrays.fill(undefinedArray,"Some value");

        for(int i= 0; i <  undefinedArray.length; i++){
            System.out.println("Undefined array value =>"+ undefinedArray[i]);
        }

        //sort

        Arrays.sort(numbersForSorting);
        Arrays.sort(charsForSorting);


        for(int i= 0; i <  numbersForSorting.length; i++){
            System.out.println("Sorted numbers array value =>"+ numbersForSorting[i]);
        }

        for(int i= 0; i <  charsForSorting.length; i++){
            System.out.println("Sorted characters array value =>"+ charsForSorting[i]);
        }

    }
}