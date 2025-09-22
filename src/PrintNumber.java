public class PrintNumber {
    int batas;
    public PrintNumber(int batas){
        this.batas = batas;
    }

    public void NumberShow() {
        for (int i = 0; i <= batas; i++) {
            System.out.println(i);
        }
    }

}   
