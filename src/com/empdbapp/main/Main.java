package com.empdbapp.main;

import java.util.List;
import java.util.Scanner;

import com.empdbapp.dao.EmployeeDAO;
import com.empdbapp.dto.Employee;

public class Main {
    public static void main(String[] args) {
        EmployeeDAO dao = new EmployeeDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Employee Database App =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee Salary");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.next();
                    System.out.print("Enter department: ");
                    String dept = sc.next();
                    System.out.print("Enter salary: ");
                    double salary = sc.nextDouble();
                    dao.addEmployee(new Employee(name, dept, salary));
                    break;
                case 2:
                    List<Employee> employees = dao.getAllEmployees();
                    if (employees.isEmpty()) {
                        System.out.println("⚠️ No employees found.");
                    } else {
                        System.out.printf("%-5s %-20s %-15s %-10s%n", "ID", "Name", "Department", "Salary");
                        System.out.println("-------------------------------------------------------------");
                        for (Employee emp : employees) {
                            System.out.printf("%-5d %-20s %-15s %-10.2f%n",
                                    emp.getId(),
                                    emp.getName(),
                                    emp.getDepartment(),
                                    emp.getSalary());
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    int idUpdate = sc.nextInt();
                    sc.nextLine(); // clear buffer

                    System.out.print("Enter new name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter new department: ");
                    String newDept = sc.nextLine();

                    System.out.print("Enter new salary: ");
                    double newSalary = sc.nextDouble();

                    dao.updateEmployee(idUpdate, newName, newDept, newSalary);
                    break;

                case 4:
                    System.out.print("Enter Employee ID: ");
                    int idDelete = sc.nextInt();
                    dao.deleteEmployee(idDelete);
                    break;
                case 5:
                    sc.close();
                    System.exit(0);
            }
        }
    }
}
