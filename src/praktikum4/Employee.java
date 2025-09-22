package praktikum4;

public class Employee {
    private String name;
    private double salary;

    protected Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    protected String getDetails(){
        return "Name: " + name + ", Salary: " + salary;
    }
    public void cetak(){
        System.out.println("Percobaaan di Class Employee");
    }
}
