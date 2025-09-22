package nestedlooping;

public class NestedLoop {
    int out, in;
    public NestedLoop(int out, int in){
        this.out = out;
        this.in = in;
    }
    public void PrintLooping(){
        for(int i=1; i<=out; i++){
            System.out.println("Outer Looping " + i);

            for(int j=1; j<=in; j++){
                System.out.println("    Inner Looping " + j);
            }
        }
    }      
}
