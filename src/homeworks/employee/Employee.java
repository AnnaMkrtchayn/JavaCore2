package homeworks.employee;

import homeworks.employee.exception.EmployeeAlreadyFiredException;
import homeworks.employee.exception.InvalidSalaryException;

import java.util.Objects;

public class Employee {
    public static final double MAX_SALARY = 10_000_000;

    private String name;
    private String surname;
    private String employeeID;
    private double salary;
    private Company company;
    private String position;
    private EmployeeStatus status;
    private Department department;

    public Employee() {
        this.status = EmployeeStatus.ACTIVE;
    }

    public Employee(String name, String surname, String employeeID, double salary,
                    Company company, String position, Department department) {
        validateSalary(salary);
        this.name = name;
        this.surname = surname;
        this.employeeID = employeeID;
        this.salary = salary;
        this.company = company;
        this.position = position;
        this.department = department;
        this.status = EmployeeStatus.ACTIVE;
    }

    private void validateSalary(double salary) {
        if (salary <= 0) {
            throw new InvalidSalaryException("Salary must be greater than 0.");
        }
        if (salary > MAX_SALARY) {
            throw new InvalidSalaryException("Salary cannot exceed 10000000.");
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(String employeeID) {
        this.employeeID = employeeID;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        validateSalary(salary);
        this.salary = salary;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public EmployeeStatus getStatus() {
        return status;
    }

    public void setStatus(EmployeeStatus status) throws EmployeeAlreadyFiredException {
        if (this.status == EmployeeStatus.FIRED && status == EmployeeStatus.FIRED) {
            throw new EmployeeAlreadyFiredException("Employee " + employeeID + " is already fired.");
        }
        this.status = status;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    @Override
    public String toString() {
        String compName = (company != null) ? company.getName() : "N/A";
        String deptInfo = (department != null)
                ? department.name() + " - " + department.getDescription()
                : "N/A";
        return "Name: " + name + "\n" +
                "Surname: " + surname + "\n" +
                "Employee ID: " + employeeID + "\n" +
                "Salary: " + salary + "\n" +
                "Company: " + compName + "\n" +
                "Position: " + position + "\n" +
                "Department: " + deptInfo + "\n" +
                "Status: " + status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(employeeID, employee.employeeID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeID);
    }
}