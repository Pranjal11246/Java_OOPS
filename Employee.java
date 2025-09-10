 class Employee1 {
    private int empNo;
    private String empName;
    private int empBasic;

    public Employee1(int empNo, String empName, int empBasic) {
        this.empNo = empNo;
        this.empName = empName;
        this.empBasic = empBasic;
    }

    public int getEmpNo() {
        return empNo;
    }

    public String getEmpName() {
        return empName;
    }

    public int getEmpBasic() {
        return empBasic;
    }

    public static void main(String[] args) {
        Employee1 emp = new Employee1(101, "John Doe", 50000);
        System.out.println("Employee Number: " + emp.getEmpNo());
        System.out.println("Employee Name: " + emp.getEmpName());
        System.out.println("Employee Basic Salary: " + emp.getEmpBasic());
    }
}
