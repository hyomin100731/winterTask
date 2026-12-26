package Salary_1213;

public class Main {
    public static void main(String[] args) {
        Manager p1 = new Manager("홍길동",3500000,13,10);
        Manager p2 = new Manager("이미림",2900000,15,5);
        Manager p3 = new Manager("김마이",5500000,20,20);

        p1.printInfo();
        System.out.println();
        p2.printInfo();
        System.out.println();
        p3.printInfo();
        System.out.println();
    }
}
