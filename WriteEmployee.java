import java.util.Scanner;

class Employee {
    private int empNo;
    private String empName;
    private int empSalary;

    public Employee(int empNo, String empName, int empSalary) {
        this.empNo = empNo;
        this.empName = empName;
        this.empSalary = empSalary;
    }

    public int getEmpNo() {
        return empNo;
    }

    public String getEmpName() {
        return empName;
    }

    public int getEmpSalary() {
        return empSalary;
    }
}

public class WriteEmployee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Number: ");
        int empNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String empName = sc.nextLine();

        System.out.print("Enter Employee Salary: ");
        int empSalary = sc.nextInt();

        Employee emp = new Employee(empNo, empName, empSalary);

        System.out.println("\n Employee Details are : ");
        System.out.println("Employee Number: " + emp.getEmpNo());
        System.out.println("Employee Name: " + emp.getEmpName());
        System.out.println("Employee Salary: " + emp.getEmpSalary());

        sc.close();
    }
}
