
package com.employee;

import java.util.List;
import java.util.Scanner;

import com.employee.model.Employee;
import com.employee.service.EmployeeService;
import com.employee.exceptions.*;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        EmployeeService employeeService = new EmployeeService();

        while (true) {

            System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Delete Employee");
            System.out.println("4. Get All Employees");
            System.out.println("5. Get Employee By ID");
            System.out.println("6. Exit");
            System.out.println("================================================");

            System.out.print("Enter Your Choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            try {

                // ADD EMPLOYEE
                if (choice == 1) {

                    Employee employee = new Employee();

                    System.out.print("Enter Employee Name: ");
                    employee.setEmployeeName(scanner.nextLine());

                    System.out.print("Enter Designation: ");
                    employee.setDesignation(scanner.nextLine());

                    System.out.print("Enter Gender: ");
                    employee.setGender(scanner.nextLine());

                    System.out.print("Enter Salary: ");
                    employee.setSalary(scanner.nextDouble());
                    scanner.nextLine();

                    System.out.print("Is Indian (true/false): ");
                    employee.setIndian(scanner.nextBoolean());
                    scanner.nextLine();

                    System.out.print("Enter PAN Number: ");
                    employee.setPanCardNumber(scanner.nextLine());

                    System.out.print("Enter Aadhaar Number: ");
                    employee.setAadharCardNumber(scanner.nextLine());

                    employeeService.add(employee);

                }

                // UPDATE EMPLOYEE
                else if (choice == 2) {

                    Employee employee = new Employee();

                    System.out.print("Enter Employee ID: ");
                    employee.setEmployeeId(scanner.nextInt());
                    scanner.nextLine();

                    System.out.print("Enter Employee Name: ");
                    employee.setEmployeeName(scanner.nextLine());

                    System.out.print("Enter Designation: ");
                    employee.setDesignation(scanner.nextLine());

                    System.out.print("Enter Gender: ");
                    employee.setGender(scanner.nextLine());

                    System.out.print("Enter Salary: ");
                    employee.setSalary(scanner.nextDouble());
                    scanner.nextLine();

                    System.out.print("Is Indian (true/false): ");
                    employee.setIndian(scanner.nextBoolean());
                    scanner.nextLine();

                    System.out.print("Enter PAN Number: ");
                    employee.setPanCardNumber(scanner.nextLine());

                    System.out.print("Enter Aadhaar Number: ");
                    employee.setAadharCardNumber(scanner.nextLine());

                    employeeService.update(employee);

                }

                // DELETE EMPLOYEE
                else if (choice == 3) {

                    System.out.print("Enter Employee ID: ");
                    int employeeId = scanner.nextInt();
                    scanner.nextLine();

                    employeeService.delete(employeeId);

                }

                // GET ALL EMPLOYEES
                else if (choice == 4) {

                    List<Employee> employees = employeeService.getAll();

                    if (employees.isEmpty()) {
                        System.out.println("No Employee Records Found!");
                    }
                    else {

                        for (Employee employee : employees) {

                             System.out.println("Employee Id : " + employee.getEmployeeId());
    System.out.println("Employee Name : " + employee.getEmployeeName());
    System.out.println("Designation : " + employee.getDesignation());
    System.out.println("Gender : " + employee.getGender());
    System.out.println("Salary : " + employee.getSalary());
    System.out.println("Indian : " + employee.isIndian());
    System.out.println("PAN Number : " + employee.getPanCardNumber());
    System.out.println("Aadhaar Number : " + employee.getAadharCardNumber());

    System.out.println("--------------------------------");
}

                    }

                }

                // GET EMPLOYEE BY ID
                else if (choice == 5) {

                    System.out.print("Enter Employee ID: ");
                    int employeeId = scanner.nextInt();
                    scanner.nextLine();

                    Employee employee =
                            employeeService.getByEmployeeId(employeeId);
                            
                             System.out.println("Employee Id : " + employee.getEmployeeId());
    System.out.println("Employee Name : " + employee.getEmployeeName());
    System.out.println("Designation : " + employee.getDesignation());
    System.out.println("Gender : " + employee.getGender());
    System.out.println("Salary : " + employee.getSalary());
    System.out.println("Indian : " + employee.isIndian());
    System.out.println("PAN Number : " + employee.getPanCardNumber());
    System.out.println("Aadhaar Number : " + employee.getAadharCardNumber());

    System.out.println("--------------------------------");



                }

                // EXIT
                else if (choice == 6) {

                    System.out.println("Thank You! Application Closed.");
                    break;

                }

                // INVALID CHOICE
                else {

                    System.out.println("Invalid Choice! Try Again.");

                }

            }
            catch (InvalidEmployeeException exception) {

                System.out.println("Error: " + exception.getMessage());

            }
            catch (Exception exception) {

                System.out.println("Error: " + exception.getMessage());
                scanner.nextLine();

            }

        }

        scanner.close();

    }

  
}
