abstract class Employee {
    private int employeeId;
    private String employeeName, department;
    private double basicSalary;

    Employee(int id, String name, String dept, double salary) {
        employeeId = id;
        employeeName = name;
        department = dept;
        basicSalary = salary;
    }

    public int getEmployeeId() { 
    	return employeeId; 
    }
    public String getEmployeeName() { 
    	return employeeName;
    }
    public String getDepartment() { 
    	return department; 
    }
    public double getBasicSalary() { 
    	return basicSalary; 
    }

    abstract double calculateSalary();
    abstract void displayEmployeeDetails();
}

class SoftwareEngineer extends Employee {
    SoftwareEngineer(int id, String name, String dept, double salary) {
        super(id, name, dept, salary);
    }

    double calculateSalary() {
        return getBasicSalary() + 0.20 * getBasicSalary() + 0.10 * getBasicSalary();
    }

    void displayEmployeeDetails() {
        System.out.println("Software Engineer : " + getEmployeeName());
    }
}

class TeamLeader extends Employee {
    TeamLeader(int id, String name, String dept, double salary) {
        super(id, name, dept, salary);
    }

    double calculateSalary() {
        return getBasicSalary() + 0.25 * getBasicSalary()
                + 0.12 * getBasicSalary() + 8000;
    }

    void displayEmployeeDetails() {
        System.out.println("Team Leader : " + getEmployeeName());
    }
}

class ProjectManager extends Employee {
    ProjectManager(int id, String name, String dept, double salary) {
        super(id, name, dept, salary);
    }

    double calculateSalary() {
        return getBasicSalary() + 0.30 * getBasicSalary()
                + 0.15 * getBasicSalary() + 20000;
    }

    void displayEmployeeDetails() {
        System.out.println("Project Manager : " + getEmployeeName());
    }
}
public class Main1 {
	 public static void main(String[] args) {

	        Employee[] emp = {
	            new SoftwareEngineer(102, "Priya", "IT", 45000),	           
	            new TeamLeader(203, "Suresh", "IT", 70000),
	            new ProjectManager(301, "Meena", "IT", 90000),
	        };

	        double total = 0, max = 0;
	        Employee highest = null;

	        for (Employee e : emp) {
	            e.displayEmployeeDetails();
	            double salary = e.calculateSalary();
	            System.out.println("Gross Salary: ₹" + salary);

	            total += salary;

	            if (salary > max) {
	                max = salary;
	                highest = e;
	            }
	        }

	        System.out.println("\nHighest Paid Employee:");
	        highest.displayEmployeeDetails();
	        System.out.println("Salary: ₹" + max);

	        System.out.println("\nAverage Salary: ₹" + (total / emp.length));
	        System.out.println("Total Monthly Expenditure: ₹" + total);
	    }
}
