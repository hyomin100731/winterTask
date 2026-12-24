package Telecom_1213;

public class Plan {
    private String name;
    private int basicFee;

    Plan(String name,int basicFee){
        this.name=name;
        this.basicFee=basicFee;
    }

    public int getFee() {
        return basicFee;
    }
    public void printInfo(){
        System.out.println("요금제 : "+ name);
        System.out.println("기본요금 : "+ basicFee+"원");
    }
}
