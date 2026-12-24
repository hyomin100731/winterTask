package Telecom_1213;

public class DataPlan extends Plan {
    private int extraData;
    private int discountRate;

    public DataPlan(String name,int basicFee,int extraData,int discountRate){
        super(name,basicFee);
        this.extraData=extraData;
        this.discountRate=discountRate;
    }

    @Override
    public int getFee() {
        int total = super.getFee()+extraData*1000;
        return total - total*discountRate/100;
    }
    public void printInfo(){
        System.out.println("<<DATA PLAN>>");
        super.printInfo();
        System.out.println("추가데이터 : "+extraData+"GB");
        System.out.println("할인율 : "+discountRate+"%");
        System.out.println("월 납부액 : "+getFee()+"원");
    }
}
