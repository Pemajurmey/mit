# Java Core Concepts — Practice Set
### 15 Scenario-Based Programming Challenges

This repository contains complete, runnable Java solutions for 15 scenario-based
practice problems covering core Object-Oriented Programming (OOP) concepts:
inheritance, abstract classes, interfaces, polymorphism, encapsulation,
collections, exception handling, and file I/O.

Every source file is self-contained, compiles independently, and includes a
`main` method that demonstrates the solution in action.

## Repository Structure

```
JavaPracticeQuestions/
├── 01-SmartWarehouse/SmartWarehouse.java
├── 02-StudentGradeFilter/StudentGradeFilter.java
├── 03-InvalidAgeProtector/InvalidAgeProtector.java
├── 04-DailySalesLog/DailySalesLog.java
├── 05-DeviceManager/DeviceManager.java
├── 06-DuplicateFinder/DuplicateFinder.java
├── 07-SafeMathCalculator/SafeMathCalculator.java
├── 08-ProductInventory/ProductInventory.java
├── 09-LogFileReader/LogFileReader.java
├── 10-ATMSimulation/ATMSimulation.java
├── 11-VehicleFleet/VehicleFleet.java
├── 12-SurveyAnalyzer/SurveyAnalyzer.java
├── 13-LibrarySystem/LibrarySystem.java
├── 14-ConfigLoader/ConfigLoader.java
└── 15-EmployeePayroll/EmployeePayroll.java
```

## Problem Index

| # | Title | Topics |
|---|-------|--------|
| 1 | The 'Smart Warehouse' | Inheritance, Abstract Classes, Interfaces |
| 2 | The 'Student Grade Filter' | ArrayList, For-each Loop, If-Else |
| 3 | The 'Invalid Age' Protector | Custom Exceptions, Throw/Catch |
| 4 | The 'Daily Sales Log' | Arrays, FileWriter, BufferedWriter |
| 5 | The 'Device Manager' | Polymorphism, Abstract Methods |
| 6 | The 'Duplicate Finder' | ArrayList, Nested Loops |
| 7 | The 'Safe Math' Calculator | Multiple Catch Blocks, Scanner |
| 8 | The 'Product Inventory' | Interfaces, Array Processing |
| 9 | The 'Log File Reader' | File Reading, String Filtering, ArrayList |
| 10 | The 'ATM Simulation' | Private Fields, Getters/Setters, Logic |
| 11 | The 'Vehicle Fleet' | Inheritance, Method Overriding |
| 12 | The 'Survey Analyzer' | Frequency Arrays, Loops |
| 13 | The 'Library System' | Interfaces, Contractual Design |
| 14 | The 'Config Loader' | Exception-driven Logic, File Creation |
| 15 | The 'Employee Payroll' | Inheritance, ArrayList, File I/O |

## How to Compile & Run

Each problem is self-contained in its own folder. From inside a problem's
folder, compile and run with:

```bash
javac *.java
java <ClassName>
```

For example:

```bash
cd 01-SmartWarehouse
javac SmartWarehouse.java
java SmartWarehouse
```

Programs that read/write files (Problems 4, 9, 14, 15) will create their
output files (`weekly_sales.txt`, `server.log`, `config.txt`,
`payroll_report.txt`) in the current working directory when run.

Problem 7 (`SafeMathCalculator`) is interactive and reads two integers from
standard input.

## Requirements

- JDK 8 or later (tested with OpenJDK 21)
- No external dependencies — uses only the Java standard library

## License

Feel free to use, adapt, or extend these examples for learning purposes.

---
//pemajurmey
