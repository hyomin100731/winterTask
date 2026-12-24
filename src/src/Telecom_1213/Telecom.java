package Telecom_1213;

public class Telecom {
    public static void main(String[] args) {
        DataPlan p1 = new DataPlan("5G 라이트", 35000, 3, 10);
        DataPlan p2 = new DataPlan("LTE 스탠다드", 29000, 5, 5);
        DataPlan p3 = new DataPlan("5G 프리미엄", 55000, 10, 20);

        p1.printInfo();
        System.out.println();

        p2.printInfo();
        System.out.println();

        p3.printInfo();
    }
}
