package homeworks.employee;

import homeworks.employee.exception.CompanyNotFoundException;
import homeworks.employee.exception.DuplicateEmployeeException;
import homeworks.employee.exception.EmployeeAlreadyFiredException;
import homeworks.employee.exception.EmployeeNotFoundException;
import homeworks.employee.exception.InvalidSalaryException;

import java.util.Scanner;

public class EmployeeDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmployeeStorage employeeStorage = new EmployeeStorage();
        CompanyStorage companyStorage = new CompanyStorage();
        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Input: ");

            int command;
            if (scanner.hasNextInt()) {
                command = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Invalid command. Please try again.");
                scanner.nextLine();
                continue;
            }

            switch (command) {
                case 0:
                    running = false;
                    System.out.println("Program finished.");
                    break;

                case 1:
                    addEmployee(scanner, employeeStorage, companyStorage);
                    break;

                case 2:
                    employeeStorage.printAll();
                    System.out.println();
                    break;

                case 3:
                    searchEmployeeById(scanner, employeeStorage);
                    break;

                case 4:
                    System.out.print("Please input company name: ");
                    String searchCompany = scanner.nextLine();
                    employeeStorage.searchByCompanyName(searchCompany);
                    System.out.println();
                    break;

                case 5:
                    addCompany(scanner, companyStorage);
                    break;

                case 6:
                    System.out.println("Companies:");
                    companyStorage.printAll();
                    System.out.println();
                    break;

                case 7:
                    searchCompanyById(scanner, companyStorage);
                    break;

                case 8:
                    printEmployeesByCompanyId(scanner, employeeStorage, companyStorage);
                    break;

                case 9:
                    changeEmployeeCompany(scanner, employeeStorage, companyStorage);
                    break;

                case 10:
                    printEmployeeCompany(scanner, employeeStorage);
                    break;

                case 11:
                    changeEmployeeStatus(scanner, employeeStorage);
                    break;

                case 12:
                    searchEmployeesByStatus(scanner, employeeStorage);
                    break;

                case 13:
                    searchEmployeesByDepartment(scanner, employeeStorage);
                    break;

                case 14:
                    changeEmployeeSalary(scanner, employeeStorage);
                    break;

                case 15:
                    System.out.println("Available statuses:");
                    for (EmployeeStatus status : EmployeeStatus.values()) {
                        System.out.println(status);
                    }
                    System.out.println();
                    break;

                case 16:
                    System.out.println("Available departments:");
                    for (Department department : Department.values()) {
                        System.out.println(department + " - " + department.getDescription());
                    }
                    System.out.println();
                    break;

                default:
                    System.out.println("Invalid command. Please try again.");
                    System.out.println();
                    break;
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("=========== EMPLOYEE MANAGEMENT ===========");
        System.out.println("0 - EXIT");
        System.out.println("1 - ADD EMPLOYEE");
        System.out.println("2 - PRINT ALL EMPLOYEES");
        System.out.println("3 - SEARCH EMPLOYEE BY ID");
        System.out.println("4 - SEARCH EMPLOYEES BY COMPANY NAME");
        System.out.println("5 - ADD COMPANY");
        System.out.println("6 - PRINT ALL COMPANIES");
        System.out.println("7 - SEARCH COMPANY BY ID");
        System.out.println("8 - PRINT EMPLOYEES BY COMPANY ID");
        System.out.println("9 - CHANGE EMPLOYEE COMPANY");
        System.out.println("10 - PRINT EMPLOYEE COMPANY");
        System.out.println("11 - CHANGE EMPLOYEE STATUS");
        System.out.println("12 - SEARCH EMPLOYEES BY STATUS");
        System.out.println("13 - SEARCH EMPLOYEES BY DEPARTMENT");
        System.out.println("14 - CHANGE EMPLOYEE SALARY");
        System.out.println("15 - PRINT AVAILABLE STATUSES");
        System.out.println("16 - PRINT AVAILABLE DEPARTMENTS");
        System.out.println("===========================================");
    }

    private static void addEmployee(Scanner scanner, EmployeeStorage employeeStorage, CompanyStorage companyStorage) {
        System.out.print("Please input employee name: ");
        String name = scanner.nextLine();

        System.out.print("Please input employee surname: ");
        String surname = scanner.nextLine();

        System.out.print("Please input employee ID: ");
        String id = scanner.nextLine();

        System.out.print("Please input employee salary: ");
        double salary;
        try {
            salary = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid salary format.");
            System.out.println();
            return;
        }

        System.out.print("Please input employee position: ");
        String position = scanner.nextLine();

        System.out.print("Please input department: ");
        String deptInput = scanner.nextLine().trim();

        System.out.print("Please input company ID: ");
        String compId = scanner.nextLine();

        try {
            Department department = Department.valueOf(deptInput);
            Company company = companyStorage.getById(compId);
            Employee emp = new Employee(name, surname, id, salary, company, position, department);
            employeeStorage.add(emp);
            System.out.println("Employee successfully added!");
        } catch (CompanyNotFoundException | DuplicateEmployeeException | InvalidSalaryException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: Invalid department.");
        }
        System.out.println();
    }

    private static void searchEmployeeById(Scanner scanner, EmployeeStorage employeeStorage) {
        System.out.print("Please input employee ID: ");
        String searchId = scanner.nextLine();
        try {
            Employee foundEmp = employeeStorage.searchByID(searchId);
            System.out.println("Employee found:");
            System.out.println(foundEmp);
        } catch (EmployeeNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println();
    }

    private static void addCompany(Scanner scanner, CompanyStorage companyStorage) {
        System.out.print("Please input company ID: ");
        String newCompId = scanner.nextLine();
        System.out.print("Please input company name: ");
        String newCompName = scanner.nextLine();
        System.out.print("Please input industry: ");
        String industry = scanner.nextLine();
        System.out.print("Please input country: ");
        String country = scanner.nextLine();

        Company newComp = new Company(newCompId, newCompName, industry, country);
        boolean companyAdded = companyStorage.add(newComp);
        if (companyAdded) {
            System.out.println("Company successfully added!");
        } else {
            System.out.println("Error: Company with ID " + newCompId + " already exists!");
        }
        System.out.println();
    }

    private static void searchCompanyById(Scanner scanner, CompanyStorage companyStorage) {
        System.out.print("Please input company ID: ");
        String searchCompId = scanner.nextLine();
        try {
            Company foundComp = companyStorage.getById(searchCompId);
            System.out.println("Company found:" + foundComp);
        } catch (CompanyNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println();
    }

    private static void printEmployeesByCompanyId(Scanner scanner, EmployeeStorage employeeStorage, CompanyStorage companyStorage) {
        System.out.print("Please input company ID: ");
        String targetCompId = scanner.nextLine();
        try {
            Company targetComp = companyStorage.getById(targetCompId);
            System.out.println("Company: " + targetComp.getName());
            System.out.println("Employees:");
            employeeStorage.searchByCompanyId(targetCompId);
        } catch (CompanyNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println();
    }

    private static void changeEmployeeCompany(Scanner scanner, EmployeeStorage employeeStorage, CompanyStorage companyStorage) {
        System.out.print("Please input employee ID: ");
        String empTargetId = scanner.nextLine();
        try {
            Employee targetEmp = employeeStorage.searchByID(empTargetId);
            System.out.println("Current company: " + (targetEmp.getCompany() != null ? targetEmp.getCompany().getName() : "None"));
            System.out.print("Please input new company ID: ");
            String newCompanyId = scanner.nextLine();
            Company nextCompany = companyStorage.getById(newCompanyId);
            targetEmp.setCompany(nextCompany);
            System.out.println("Employee company successfully changed!");
            System.out.println("New company: " + nextCompany.getName());
        } catch (EmployeeNotFoundException | CompanyNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println();
    }

    private static void printEmployeeCompany(Scanner scanner, EmployeeStorage employeeStorage) {
        System.out.print("Please input employee ID: ");
        String eTargetId = scanner.nextLine();
        try {
            Employee eObj = employeeStorage.searchByID(eTargetId);
            System.out.println("Employee: " + eObj.getName() + " " + eObj.getSurname());
            if (eObj.getCompany() != null) {
                System.out.println("Company information:" + eObj.getCompany());
            } else {
                System.out.println("This employee does not work in any company.");
            }
        } catch (EmployeeNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println();
    }

    private static void changeEmployeeStatus(Scanner scanner, EmployeeStorage employeeStorage) {
        System.out.print("Enter employee ID: ");
        String id = scanner.nextLine().trim();
        try {
            Employee emp = employeeStorage.searchByID(id);
            System.out.println("Current status: " + emp.getStatus());
            System.out.print("Enter new status: ");
            String statusInput = scanner.nextLine().trim();
            EmployeeStatus newStatus = EmployeeStatus.valueOf(statusInput);
            emp.setStatus(newStatus);
            System.out.println("Employee status successfully updated.");
        } catch (EmployeeNotFoundException | EmployeeAlreadyFiredException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: Invalid status value.");
        } finally {
            System.out.println("Operation finished.");
        }
        System.out.println();
    }

    private static void searchEmployeesByStatus(Scanner scanner, EmployeeStorage employeeStorage) {
        System.out.print("Enter status: ");
        String statusInput = scanner.nextLine().trim();
        try {
            EmployeeStatus status = EmployeeStatus.valueOf(statusInput);
            employeeStorage.searchByStatus(status);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: Invalid status value.");
        }
        System.out.println();
    }

    private static void searchEmployeesByDepartment(Scanner scanner, EmployeeStorage employeeStorage) {
        System.out.print("Enter department: ");
        String deptInput = scanner.nextLine().trim();
        try {
            Department department = Department.valueOf(deptInput);
            employeeStorage.searchByDepartment(department);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: Invalid department value.");
        }
        System.out.println();
    }

    private static void changeEmployeeSalary(Scanner scanner, EmployeeStorage employeeStorage) {
        System.out.print("Enter employee ID: ");
        String id = scanner.nextLine().trim();
        try {
            Employee emp = employeeStorage.searchByID(id);
            System.out.println("Current salary: " + emp.getSalary());
            System.out.print("Enter new salary: ");
            double newSalary = Double.parseDouble(scanner.nextLine().trim());
            emp.setSalary(newSalary);
            System.out.println("Salary successfully updated.");
        } catch (EmployeeNotFoundException | InvalidSalaryException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid salary format.");
        }
        System.out.println();
    }
}