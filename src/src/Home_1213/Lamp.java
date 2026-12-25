package Home_1213;

public class Lamp implements Switchable{
    private int brightness;
    public Lamp(int brightness){
        this.brightness = brightness;
    }

    @Override
    public void turnOn() {
        System.out.println("전등을 켭니다. (밝기 : "+brightness+"단계)");
    }
    public void turnOff(){
        System.out.println("전등을 끕니다.");
    }
}
