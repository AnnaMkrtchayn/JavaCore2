package homeworks.employee.exception;

public class EmployeeAlreadyFiredException extends Exception {
    public EmployeeAlreadyFiredException(String message) {
        super(message);
    }
}