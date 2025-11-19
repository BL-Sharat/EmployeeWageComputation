package employee;

import java.util.Scanner;

public class EmployeeWageMain {

    public static void main(String[] args) {
        System.out.println("Welcome to Employee Wage Computation Program");

        Employee emp = new Employee("ABC Company");

        Scanner sc = new Scanner(System.in);

        System.out.println("\nSelect Use Case to run (1-8):");
        System.out.println("1: Check Attendance");
        System.out.println("2: Calculate Daily Wage");
        System.out.println("3: Part Time Wage");
        System.out.println("4: Switch Case Example");
        System.out.println("5: Monthly Wage (20 Days)");
        System.out.println("6: Wage till Max Hours/Days");
        System.out.println("7: Refactor using Class/Methods");
        System.out.println("8: Multiple Companies");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Employee Present? " + emp.isPresent());
                break;

            case 2:
                boolean fullTime = true; // assuming full-time for UC2
                System.out.println("Daily Wage: " + emp.calculateDailyWage(fullTime));
                break;

            case 3:
                boolean isFullTime = false; // Part-time
                System.out.println("Part-Time Daily Wage: " + emp.calculateDailyWage(isFullTime));
                break;

            case 4:
                int day = 3;
                switch (day) {
                    case 1:
                        System.out.println("Day 1");
                        break;
                    case 2:
                        System.out.println("Day 2");
                        break;
                    default:
                        System.out.println("Other Day");
                        break;
                }
                break;

            case 5:
                emp.calculateMonthlyWage();
                break;

            case 6:
                emp.calculateMonthlyWage();
                break;

            case 7:
                emp.calculateMonthlyWage();
                break;

            case 8:
                Employee.computeWageForCompany("XYZ Company", 25, 22, 120);
                Employee.computeWageForCompany("LMN Company", 20, 20, 100);
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
