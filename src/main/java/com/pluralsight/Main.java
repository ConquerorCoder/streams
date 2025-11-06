package com.pluralsight;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//my program.java cause im lazy
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Person> people = new ArrayList<>();
        people.add(new Person("Christian", "Daniel", 23));
        people.add(new Person("Tai", "Bronz", 25));
        people.add(new Person("Jumza", "Jones", 25));
        people.add(new Person("Bercy", "Sevens", 28));
        people.add(new Person("Zavon", "Baggs", 26));
        people.add(new Person("Boe", "Cardos", 27));
        people.add(new Person("Kill", "Bnota", 28));
        people.add(new Person("Biris", "Gonzales", 24));
        people.add(new Person("Canuel", "Tirhane", 29));
        people.add(new Person("Bombinque", "Sing", 27));

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a name to search: ");
        String name = scanner.nextLine();

        List<Person> matches = new ArrayList<>();

        for (Person p : people) {
            if (p.getFirstName().equalsIgnoreCase(name) ||
                    p.getLastName().equalsIgnoreCase(name)) {
                matches.add(p);
            }
        }

        System.out.println("Matches:");
        for (Person p : matches) {
            System.out.println(p.getFirstName() + " " + p.getLastName());
        }
        int totalAge = 0;
        int oldest = Integer.MIN_VALUE;
        int youngest = Integer.MAX_VALUE;

        for (Person p : people) {
            int age = p.getAge();
            totalAge += age;
            if (age > oldest) oldest = age;
            if (age < youngest) youngest = age;
        }

        double avgAge = (double) totalAge / people.size();
        System.out.printf("Average Age: %.1f\n", avgAge);
        System.out.println("Oldest: " + oldest);
        System.out.println("Youngest: " + youngest);
    }
}
