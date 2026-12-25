package Home_1213;

public class main {
    public static void main(String[] args) {
        TV tv = new TV(7);
        Lamp lamp = new Lamp(3);

        tv.turnOn();
        lamp.turnOn();
        tv.turnOff();
        lamp.turnOff();
    }
}
