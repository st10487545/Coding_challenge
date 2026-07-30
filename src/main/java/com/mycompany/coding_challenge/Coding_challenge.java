/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.coding_challenge;

import java.util.Scanner;

/**
 *
 * @author emeris
 */
public class Coding_challenge {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int numStudents = Integer.parseInt(input.nextLine());

        // column 0 = student number, 1-3 = challenge marks, 4 = total, 5 = percentage
        double[][] students = new double[numStudents][6];

        for (int i = 0; i < numStudents; i++)
        {
            System.out.println();
            System.out.println("Enter details for student " + (i + 1));

            System.out.print("Student number: ");
            students[i][0] = Double.parseDouble(input.nextLine());

            System.out.print("Challenge 1 mark: ");
            students[i][1] = Double.parseDouble(input.nextLine());

            System.out.print("Challenge 2 mark: ");
            students[i][2] = Double.parseDouble(input.nextLine());

            System.out.print("Challenge 3 mark: ");
            students[i][3] = Double.parseDouble(input.nextLine());

            students[i][4] = students[i][1] + students[i][2] + students[i][3];
            students[i][5] = (students[i][4] / 300.0) * 100.0;
        }

        System.out.println();
        System.out.println("UNSORTED RESULTS");
        printTable(students, numStudents);

        double[][] sortedStudents = bubbleSortDescending(students, numStudents);

        System.out.println();
        System.out.println("SORTED RESULTS");
        printTable(sortedStudents, numStudents);

        input.close();
    }

    public static double[][] bubbleSortDescending(double[][] original, int numStudents)
    {
        double[][] sorted = new double[numStudents][6];
        for (int i = 0; i < numStudents; i++)
        {
            for (int j = 0; j < 6; j++)
            {
                sorted[i][j] = original[i][j];
            }
        }

        for (int i = 0; i < numStudents - 1; i++)
        {
            for (int j = 0; j < numStudents - 1 - i; j++)
            {
                if (sorted[j][4] < sorted[j + 1][4])
                {
                    double[] temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }

        return sorted;
    }

    public static void printTable(double[][] students, int numStudents)
    {
        System.out.printf("%-12s%-14s%-14s%-14s%-10s%n",
                "Student No", "Challenge 1", "Challenge 2", "Challenge 3", "Percentage");
        System.out.println("*".repeat(60));

        for (int i = 0; i < numStudents; i++)
        {
            int studentNo = (int) students[i][0];
            int c1 = (int) students[i][1];
            int c2 = (int) students[i][2];
            int c3 = (int) students[i][3];
            String percentage = formatPercentage(students[i][5]);

            System.out.printf("%-12d%-14d%-14d%-14d%-10s%n",
                    studentNo, c1, c2, c3, percentage);
        }
    }

    public static String formatPercentage(double value)
    {
        String formatted = String.format("%.2f", value);
        formatted = formatted.replace('.', ',');
        return formatted + "%";
    }
}
    

