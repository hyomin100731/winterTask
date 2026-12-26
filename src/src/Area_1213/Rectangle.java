package Area_1213;

public class Rectangle extends Shape{
    Rectangle(){
        super("사각형");
    }
    @Override
    public double calcArea(int a, int b) {
        return a*b;
    }

    @Override
    public void printResult(int a, int b) {
        super.printResult(a, b);
    }
}
