package org.example;


import org.example.ArrayFrequency.ArrayFrequencyAssignment;
import org.example.NumberResistance.NumberResistanceAssignment;

public class Main {
    public static void main(String[] args) {

        NumberResistanceAssignment resistanceAssignment = new NumberResistanceAssignment();
        int numberWithSpecificResistance = resistanceAssignment.trovaIlNumeroConFrequenza(7);
        System.out.println(numberWithSpecificResistance);

        ArrayFrequencyAssignment arrayFrequencyAssignment = new ArrayFrequencyAssignment();
        int[] array1 = {55, 42, 88, 42, 88, 42};
        System.out.println(arrayFrequencyAssignment.getMaxFrequente(array1));

        int[] array2 = {1, 52, 52, 52, 1, 56, 1, 54, 54, 1, 54};
        System.out.println(arrayFrequencyAssignment.getMaxFrequenti(array2,3));

    }
}
