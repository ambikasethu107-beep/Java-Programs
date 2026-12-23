
import java.util.Scanner;

class Employee {
    private String name;
    private String empId;
    private double basicSalary;

    Employee(String name, String empId, double basicSalary) {
        this.name = name;
        this.empId = empId;
        this.basicSalary = basicSalary;
    }

    public String getName() {
        return name;
    }

    public String getEmpId() {
        return empId;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public double calculateSalary() {
        return basicSalary;
    }

    public void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + empId);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

class Developer extends Employee {
    protected double technicalAllowance;

    Developer(String name, String id, double salary,
              double technicalAllowance) {
        super(name, id, salary);
        this.technicalAllowance = technicalAllowance;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + technicalAllowance;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Role: Developer");
        System.out.println("Technical Allowance: " + technicalAllowance);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

class JavaDeveloper extends Developer {
    private String skillLevel;
    private double javaBonus;

    JavaDeveloper(String name, String id, double salary,
                  double allowance, String skillLevel, double javaBonus) {
        super(name, id, salary, allowance);
        this.skillLevel = skillLevel;
        this.javaBonus = javaBonus;
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + javaBonus;
    }

    @Override
    public void display() {
        System.out.println("Employee Name: " + getName());
        System.out.println("Employee ID: " + getEmpId());
        System.out.println("Role: Java Developer");
        System.out.println("Basic Salary: " + getBasicSalary());
        System.out.println("Technical Allowance: " + technicalAllowance);
        System.out.println("Skill Level: " + skillLevel);
        System.out.println("Java Bonus: " + javaBonus);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

class PythonDeveloper extends Developer {
    private String skillLevel;
    private double pythonBonus;

    PythonDeveloper(String name, String id, double salary,
                    double allowance, String skillLevel, double pythonBonus) {
        super(name, id, salary, allowance);
        this.skillLevel = skillLevel;
        this.pythonBonus = pythonBonus;
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + pythonBonus;
    }

    @Override
    public void display() {
        System.out.println("Employee Name: " + getName());
        System.out.println("Employee ID: " + getEmpId());
        System.out.println("Role: Python Developer");
        System.out.println("Basic Salary: " + getBasicSalary());
        System.out.println("Technical Allowance: " + technicalAllowance);
        System.out.println("Skill Level: " + skillLevel);
        System.out.println("Python Bonus: " + pythonBonus);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

class Manager extends Employee {
    private double managementAllowance;

    Manager(String name, String id, double salary,
            double managementAllowance) {
        super(name, id, salary);
        this.managementAllowance = managementAllowance;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + managementAllowance;
    }

    @Override
    public void display() {
        System.out.println("Employee Name: " + getName());
        System.out.println("Employee ID: " + getEmpId());
        System.out.println("Role: Manager");
        System.out.println("Basic Salary: " + getBasicSalary());
        System.out.println("Management Allowance: " + managementAllowance);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

public class EmployeeSalaryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String role = sc.nextLine();
        String name = sc.nextLine();
        String id = sc.nextLine();
        double salary = sc.nextDouble();

        Employee emp = null;

        switch (role.toLowerCase()) {
            case "developer":
                double devAllowance = sc.nextDouble();
                emp = new Developer(name, id, salary, devAllowance);
                break;

            case "javadeveloper":
                double javaAllowance = sc.nextDouble();
                sc.nextLine();
                String javaSkill = sc.nextLine();
                double javaBonus = sc.nextDouble();

                emp = new JavaDeveloper(name, id, salary,
                        javaAllowance, javaSkill, javaBonus);
                break;

            case "pythondeveloper":
                double pythonAllowance = sc.nextDouble();
                sc.nextLine();
                String pythonSkill = sc.nextLine();
                double pythonBonus = sc.nextDouble();

                emp = new PythonDeveloper(name, id, salary,
                        pythonAllowance, pythonSkill, pythonBonus);
                break;

            case "manager":
                double managerAllowance = sc.nextDouble();
                emp = new Manager(name, id, salary, managerAllowance);
                break;

            default:
                System.out.println("Invalid Employee Role");
        }

        if (emp != null) {
            emp.display();
        }

        sc.close();
    }
}
