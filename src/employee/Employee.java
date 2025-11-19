package employee;

import java.util.Random;

public class Employee {

    
    public static final int FULL_TIME_HOUR = 8;
    public static final int PART_TIME_HOUR = 4;
    public static final int WAGE_PER_HOUR = 20;
    public static final int MAX_WORKING_DAYS = 20;
    public static final int MAX_WORKING_HOURS = 100;

  
    private String company;
    private int totalWage;

    public Employee(String company) {
        this.company = company;
        this.totalWage = 0;
    }

   
    public boolean isPresent() {
        Random rand = new Random();
        return rand.nextBoolean();  
    }

    
    public int calculateDailyWage(boolean isFullTime) {
        int hours = isFullTime ? FULL_TIME_HOUR : PART_TIME_HOUR;
        return hours * WAGE_PER_HOUR;
    }

   
    public void calculateMonthlyWage() {
        int totalHours = 0;
        int day = 1;
        Random rand = new Random();

        while (day <= MAX_WORKING_DAYS && totalHours < MAX_WORKING_HOURS) {
            boolean isPresent = rand.nextBoolean();
            int hoursWorked = 0;

            if (isPresent) {
               
                hoursWorked = rand.nextBoolean() ? FULL_TIME_HOUR : PART_TIME_HOUR;
            }

            int dailyWage = hoursWorked * WAGE_PER_HOUR;
            totalWage += dailyWage;
            totalHours += hoursWorked;

            System.out.printf("Day %d: Hours Worked = %d, Daily Wage = %d%n", day, hoursWorked, dailyWage);
            day++;
        }

        System.out.println("Total Wage for " + company + ": " + totalWage);
    }

    // UC8: Compute Wage for Multiple Companies
    public static int computeWageForCompany(String company, int wagePerHour, int maxDays, int maxHours) {
        int totalWage = 0;
        int totalHours = 0;
        Random rand = new Random();
        int day = 1;

        System.out.println("Company: " + company);

        while (day <= maxDays && totalHours < maxHours) {
            boolean isPresent = rand.nextBoolean();
            int hoursWorked = 0;

            if (isPresent) {
                hoursWorked = rand.nextBoolean() ? FULL_TIME_HOUR : PART_TIME_HOUR;
            }

            int dailyWage = hoursWorked * wagePerHour;
            totalWage += dailyWage;
            totalHours += hoursWorked;

            System.out.printf("Day %d: Hours Worked = %d, Daily Wage = %d%n", day, hoursWorked, dailyWage);
            day++;
        }

        System.out.println("Total Wage: " + totalWage);
        return totalWage;
    }

    public int getTotalWage() {
        return totalWage;
    }
}
