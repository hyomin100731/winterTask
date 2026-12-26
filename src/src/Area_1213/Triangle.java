package Area_1213;

public class Triangle extends Shape{

     Triangle(){
         super("삼각형");
     }

    @Override
    public double calcArea(int a, int b) {
        return (a*b)/2.0;
    }

    @Override
    public void printResult(int a, int b) {
         super.printResult(a, b);
    }
}
