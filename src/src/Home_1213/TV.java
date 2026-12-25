package Home_1213;

public class TV implements Switchable{
    private int channel;

    public TV(int channel){
        this.channel=channel;
    }

    @Override
    public void turnOn() {
        System.out.println("TV를 켭니다. (채널 : "+channel+")");
    }

    @Override
    public void turnOff() {
        System.out.println("TV를 끕니다.");
    }
}
