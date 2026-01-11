package com.example.module4;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double sum = 0;
        double max = 0;
        double min = 100;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Enter grade " + i + ": ");
            double grade = input.nextDouble();
            sum += grade;
            if (grade > max) max = grade;
            if (grade < min) min = grade;
        }
        double average = sum / 10;
        System.out.println("\nAverage: " + average);
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
        input.close();
    }
}
