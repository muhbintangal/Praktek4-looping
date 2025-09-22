package praktikum4;

public class View {
    public static void main(String[] args) {
        Employee emp = new Employee("Dilan", 4_000_000);
        emp.cetak();
        System.out.println(emp.getDetails());
        System.out.println("=========================");

        Manager mgr = new Manager("Milea", 5_000_000, "Marketing");
        mgr.cetak();
        System.out.println(mgr.getDetails());
    }
}
