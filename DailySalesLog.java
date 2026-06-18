//pemajurmey

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

abstract class Employee {
    protected String name;

    public Employee(String name) {
        this.name = name;
    }

    public abstract double calculatePay();

    @Override
    public String toString() {
        return name + " - Pay: $" + String.format("%.2f", calculatePay());
    }
}

class FullTime extends Employee {
    private double monthlySalary;

    public FullTime(String name, double monthlySalary) {
        super(name);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculatePay() {
        return monthlySalary;
    }
}

class Contractor extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public Contractor(String name, double hourlyRate, int hoursWorked) {
        super(name);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {
        return hourlyRate * hoursWorked;
    }
}

public class EmployeePayroll {
    public static void main(String[] args) {
        ArrayList<Employee> staff = new ArrayList<>();
        staff.add(new FullTime("Pema", 3500.00));
        staff.add(new Contractor("Sonam", 25.0, 120));
        staff.add(new FullTime("Tenzin", 4200.00));
        staff.add(new Contractor("Dolma", 30.0, 80));

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("payroll_report.txt"))) {
            for (Employee e : staff) {
                System.out.println(e);
                bw.write(e.toString());
                bw.newLine();
            }
            System.out.println("\nPayroll report exported to payroll_report.txt");
        } catch (IOException e) {
            System.out.println("Error writing payroll report: " + e.getMessage());
        }
    }
}
