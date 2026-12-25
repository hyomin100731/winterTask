package Calc_1213;

public class Multiply extends Operation{
    public Multiply(){
        super("곱셈","*");
    }

    @Override
    public int calculate(int a, int b) {
        return a*b;
    }
}
