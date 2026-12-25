package Shop_1213;

public enum Membership {
    BASIC("일반",0),SLIVER("실버",5),GOLD("골드",10);

    private String label;
    private int discountRate;

    Membership(String label,int discountRate){
        this.label=label;
        this.discountRate=discountRate;
    }

    public String getLabel() {
        return label;
    }
    public int getDiscountRate(){
        return discountRate;
    }
    public int getPayment(int price){
        return price -(price*discountRate/100);
    }
}
