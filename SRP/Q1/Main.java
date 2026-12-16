package SRP.Q1;
class Employee{
    private int id;
    private String name;
    private double monthlySalary;
    Employee(int id, String name, double monthlySalary) {
        this.id = id;
        this.name = name;
        this.monthlySalary = monthlySalary;
    }
    double getmonthlySalary(){
        return monthlySalary;
    }
    String getname(){
        return name;
    }
}
class CalculateSalary{
    public static double calculateAnnualSalary(Employee e) {
        return e.getmonthlySalary() * 12;
    }
}

class ReportGenerator{
    static void generateReport(Employee e) {
        System.out.println("Employee: " + e.getname());
        System.out.println("Salary: " + e.getmonthlySalary());
    }
}
class EmployeeRepository {
    public static  void saveToDatabase(Employee e) {
        System.out.println(e.getname() + " saved to database");
    }
}
public class Main{
    public static void main(String[] args) {
        Employee e = new Employee(10, "Sid", 100000);
        System.out.println(CalculateSalary.calculateAnnualSalary(e));
        ReportGenerator.generateReport(e);
        EmployeeRepository.saveToDatabase(e);
    }
}