package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Manager manager = new Manager("Daella", 10000, 3000, "IT");
        manager.displayInfo();

        System.out.println("--------------------------------------------");


        Programmer programmer = new Programmer("lynda", 160, 25, "Java");
        programmer.displayInfo();
    }
}