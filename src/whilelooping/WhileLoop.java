package whilelooping;

public class WhileLoop {
    int cond;
    public WhileLoop(int cond){
        this.cond = cond;
    }
    public void Looping(){
        int i = 0;
        while(i <= 5){
            System.out.println(i);
            i++;
        }
    }
}
