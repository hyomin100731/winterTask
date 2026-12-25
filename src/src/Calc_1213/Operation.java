package Calc_1213;

public abstract class Operation {
    private String name;
    private String symbol;

    public Operation(String name, String symbol){
        this.name =name;
        this.symbol=symbol;
    }
    public abstract int calculate(int a, int b);

    public void printResult(int a, int b){
        System.out.println("연산 : "+name);
        System.out.println("결과 : "+a+" "+symbol+" "+b+" = "+ calculate(a,b));
    }
}
