/**
 * Java program to find numbers dividable by 3.
 */

package com.numbers;

import java.util.LinkedList;
import java.util.List;

/**
 * Main method.
 */
public class Main {

    // Main method to run java program
    public static void main(String[] args) {

        // Creating LinkedList to store numbers
        List<Integer> list = new LinkedList<>();

        // Adding 1500 numbers
        for (int index = 0; index < 1500; index++) {

            list.add(index);

        }

        // Check if numbers are dividable by 3.
        for (int index = 0; index < 1500; index++) {

            // Storing number
            int number = list.get(index);

            // Condition
            if (number % 3 == 0) {

                //Printing the result to console
                System.out.println(number + " is dividable by 3.");

            } else {

                //Printing the result to console
                System.out.println(number + " is not dividable by 3.");

            }
        }
    }
}