package Carrier_1213;

public class Car extends Vehicle{
    Car(String model){
        super(model);
    }

    @Override
    public void showInfo() {
        System.out.println(getModel()+" : 휘발유");
    }
}
