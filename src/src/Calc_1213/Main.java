package Calc_1213;

public class Main {
    public static void main(String[] args) {
        Add add = new Add();
        Multiply multiply = new Multiply();

        add.printResult(7,3);
        System.out.println();
        multiply.printResult(7,3);
        System.out.println();
        add.printResult(15,28);
        System.out.println();
        multiply.printResult(12,5);
    }
}
