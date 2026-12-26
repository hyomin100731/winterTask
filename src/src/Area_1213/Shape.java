package Area_1213;

public abstract class Shape {
    private String name;

    Shape(String name){
        this.name=name;
    }
    public abstract double calcArea(int a, int b);
    public void printResult(int a,int b){
        System.out.println("도형 : "+name);
        System.out.println("밑변 : "+a);
        System.out.println("높이 : "+b);
        System.out.println("넓이 : "+calcArea(a,b));
    }
}
