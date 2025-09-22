package triangle;

public class Triangle {
    int out;
    public Triangle(int out){
        this.out = out;
    }

    public void PrintTriangle(){
        for(int i=1; i<=out; i++){
            for(int j=out; j>=i; j--){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}   
