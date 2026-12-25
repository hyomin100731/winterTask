package Calc_1213;

public class Add extends Operation {

    public Add(){
        super("덧셈","+");
    }

    @Override
    public int calculate(int a, int b) {
        return a+b;
    }
}
