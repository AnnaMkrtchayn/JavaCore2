package homeworks.employee;

import homeworks.employee.exception.DuplicateEmployeeException;
import homeworks.employee.exception.EmployeeNotFoundException;

public class EmployeeStorage {
    private Employee[] employees = new Employee[10];
    private int size = 0;

    public void add(Employee employee) throws DuplicateEmployeeException {
        for (int i = 0; i < size; i++) {
            if (employees[i].getEmployeeID() != null &&
                    employees[i].getEmployeeID().equals(employee.getEmployeeID())) {
                throw new DuplicateEmployeeException("Employee with ID " + employee.getEmployeeID() + " already exists.");
            }
        }

        if (size == employees.length) {
            Employee[] temp = new Employee[employees.length + 5];
            System.arraycopy(employees, 0, temp, 0, employees.length);
            employees = temp;
        }
        employees[size++] = employee;
    }

    public void printAll() {
        if (size == 0) {
            System.out.println("No employees found.");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.println("Employee " + (i + 1) + ":");
            System.out.println(employees[i]);
            System.out.println();
        }
    }

    public Employee searchByID(String id) throws EmployeeNotFoundException {
        for (int i = 0; i < size; i++) {
            if (employees[i].getEmployeeID() != null && employees[i].getEmployeeID().equals(id)) {
                return employees[i];
            }
        }
        throw new EmployeeNotFoundException("Employee with ID " + id + " not found.");
    }

    public void searchByCompanyName(String companyName) {
        boolean found = false;
        System.out.println("Employees:");
        for (int i = 0; i < size; i++) {
            if (employees[i].getCompany() != null &&
                    companyName.equals(employees[i].getCompany().getName())) {
                System.out.println(employees[i].getEmployeeID() + " - " + employees[i].getName() + " " + employees[i].getSurname());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees found for company name " + companyName + ".");
        }
    }

    public void searchByCompanyId(String companyId) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (employees[i].getCompany() != null &&
                    companyId.equals(employees[i].getCompany().getCompanyId())) {
                System.out.println(employees[i].getEmployeeID() + " - " + employees[i].getName() + " " + employees[i].getSurname());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees found for company ID " + companyId + ".");
        }
    }

    public void searchByStatus(EmployeeStatus status) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (employees[i].getStatus() == status) {
                System.out.println(employees[i].getEmployeeID() + " - " + employees[i].getName() + " " + employees[i].getSurname());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees found with status " + status + ".");
        }
    }

    public void searchByDepartment(Department department) {
        boolean found = false;
        System.out.println("Employees in " + department + ":");
        for (int i = 0; i < size; i++) {
            if (employees[i].getDepartment() == department) {
                System.out.println(employees[i].getEmployeeID() + " - " + employees[i].getName() + " " + employees[i].getSurname());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees found in department " + department + ".");
        }
    }
}