package praktikum4;

public class DemoCircle {
    public static void main(String[] args) {
        Circle cr = new Circle(2,3,5);
        Circle cr2 = new Circle(2,3);

        System.out.println("Lingkaran Konstruktor 3 parameter" );
        System.out.println("Keliling Lingkaran = " +cr.keliling());
        System.out.println("Luas Lingkaran = " +cr.luas());
        System.out.println();


        System.out.println("Lingkaran Konstruktor 2 parameter" );
        System.out.println("Keliling Lingkaran = " +cr2.keliling());
        System.out.println("Luas Lingkaran = " +cr2.luas());        
        


    }
}
