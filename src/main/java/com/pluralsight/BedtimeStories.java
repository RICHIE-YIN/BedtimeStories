package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

public class BedtimeStories {
    static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {

        showStories();
    }
    public static void showStories() {
        try {
            System.out.println("test");
            System.out.println(""" 
                    What book would you like to read?
                    1.) Goldilocks
                    2.) Hansel and Gretel
                    3.) Mary had a little lamb
                    use number key to make a selection
                    """);
            FileReader fileReader;
            BufferedReader bufReader;
            int answer = Integer.parseInt(scanner.nextLine());
            int counter = 1;
            if(answer == 1) {
                fileReader = new FileReader("src/main/java/com/pluralsight/DataFiles/goldilocks.txt");
                bufReader = new BufferedReader(fileReader);
                String input;
                while ((input = bufReader.readLine()) != null) {
                    System.out.println(counter + ". " + input);
                    counter++;
                }
            } else if (answer == 2) {
                fileReader = new FileReader("src/main/java/com/pluralsight/DataFiles/hansel_and_gretel.txt");
                bufReader = new BufferedReader(fileReader);
                String input;
                while ((input = bufReader.readLine()) != null) {
                    System.out.println(counter + ". " + input);
                    counter++;
                }
            } else if (answer == 3) {
                fileReader = new FileReader("src/main/java/com/pluralsight/DataFiles/mary_had_a_little_lamb.txt");
                bufReader = new BufferedReader(fileReader);
                String input;
                while ((input = bufReader.readLine()) != null) {
                    System.out.println(counter + ". " + input);
                    counter++;
                }
            }

        } catch (Exception e) {
//            throw new RuntimeException(e);
        }
    }
}
