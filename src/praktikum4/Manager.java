package praktikum4;

public class Manager extends Employee {
    private String dept;

    public Manager(String name, double salary, String dept) {
        super(name, salary);
        this.dept = dept;
    }

    public String getDept() {
        return dept;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + ", Dept: " + dept;
    }

    @Override
    public void cetak() {
        System.out.println("Percobaan di Class Manager");
    }
    
}