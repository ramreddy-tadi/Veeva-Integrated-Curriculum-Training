package partA_Java;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

abstract class Employee
{
    private int id;
    private String name;
    private String dept;

    public Employee(int id, String name, String dept) {
        this.id = id;
        this.name = name;
        this.dept = dept;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDept() {
        return dept;
    }

    abstract double calculateSalary();
}
class FullTimeEmployee extends Employee
{
     double baseSalary,bonus;

    public FullTimeEmployee(int id, String name, String dept, double baseSalary, double bonus) {
        super(id, name, dept);
        this.baseSalary = baseSalary;
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return baseSalary+bonus;
    }
}
class ContractEmployee extends Employee
{
    double hourlyRate;
    int hoursWorked;
    public ContractEmployee(int id, String name, String dept, double hourlyRate, int hoursWorked) {
        super(id, name, dept);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    double calculateSalary() {
        return hourlyRate*hoursWorked;
    }
}
public class PayrollManager{
    static List<Employee> li = new ArrayList<>();
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        li.add(new FullTimeEmployee(1,"ram","it",60000,10000));
        li.add(new ContractEmployee(2,"ravi","it",500,100));
        li.add(new FullTimeEmployee(3,"reddy","hr",55000,5000));
        System.out.println("enter threshold value");
        double threshold=sc.nextDouble();
        Map<String, Double> ans1 =getDepartmentWiseTotalSalary();
        List<String> ans2=getTopEarners(threshold);
        System.out.println("department wise total salary "+ans1);
        System.out.println("top earners "+ans2);

    }
    public static Map<String, Double> getDepartmentWiseTotalSalary()
    {
        return li.stream().collect(Collectors.groupingBy(Employee::getDept, Collectors.summingDouble(Employee::calculateSalary)));
    }
    public static List<String> getTopEarners(double threshold)
    {
        return li.stream().filter(e -> e.calculateSalary() > threshold).map(Employee::getName).sorted().toList();
    }
}





