package org.example;

public class Programmer extends Employee{

    private int workingHours;
    private double hourlyRate;
    private String programmingLanguage;

    public Programmer(String name, int workingHours, double hourlyRate, String programmingLanguage) {
        super(name);
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public double calculateSalary() {
        return workingHours * hourlyRate;
    }

    @Override
    public void displayInfo() {
        System.out.println("Programmer Name: " + getName());
        System.out.println("Programming Language: " + programmingLanguage);
        System.out.println("Working Hours: " + workingHours);
        System.out.println("Hourly Rate: " + hourlyRate);
        System.out.println("Total Salary: " + calculateSalary());

    }
}
