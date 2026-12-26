package Carrier_1213;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Vehicle []  vehicles = new Vehicle[5];

        vehicles[0] = new Car("그랜저");
        vehicles[1] = new Bus("유니버스");
        vehicles[2] = new Bus("그랜버드");
        vehicles[3] = new Car("팰리세이드");
        vehicles[4] = new Bus("에어로시티");

        System.out.println("<<자동차 모델 및 연료>>");
        for (Vehicle vehicle : vehicles) {
            vehicle.showInfo();
        }
    }
}
