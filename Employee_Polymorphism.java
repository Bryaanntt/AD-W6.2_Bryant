class Employee {

    String name;
    double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double calculateSalary() {
        return baseSalary;
    }

    public String getRole() {
        return "Employee";
    }

    public void printInfo() {
        System.out.println("Name: " + name);
        System.out.println("Role: " + getRole());
        System.out.println("Salary: " + calculateSalary());
    }
}

class Manager extends Employee {

    public Manager(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double calculateSalary() {
        return baseSalary + 2000000;
    }

    @Override
    public String getRole() {
        return "Manager";
    }
}

class Programmer extends Employee {

    public Programmer(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double calculateSalary() {
        return baseSalary + 1000000;
    }

    @Override
    public String getRole() {
        return "Programmer";
    }
}

class Intern extends Employee {

    public Intern(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double calculateSalary() {
        return baseSalary + 200000;
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}

public class Employee_Polymorphism {

    public static void main(String[] args) {

        Employee[] employees = new Employee[4];

        employees[0] = new Manager("Alya", 0);
        employees[1] = new Programmer("Budi", 0);
        employees[2] = new Programmer("Citra", 500000);
        employees[3] = new Intern("Dina", 1000000);

        for (Employee e : employees) {
            e.printInfo();
            System.out.println();
        }
    }
}