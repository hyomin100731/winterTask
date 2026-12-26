package Carrier_1213;

public class Bus extends Vehicle{
    Bus(String model){
        super(model);
    }

    @Override
    public void showInfo() {
        System.out.println(getModel()+" : 경유");
    }
}
