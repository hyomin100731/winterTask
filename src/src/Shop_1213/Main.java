package Shop_1213;

public class Main {
    public static void main(String[] args) {
        for(Membership m : Membership.values()){
            System.out.println(m.getLabel()+" : 할인 "+m.getDiscountRate()+"%");
        }
        System.out.println();

        Membership member = Membership.valueOf("GOLD");
        int price= 50000;
        System.out.println("등급 : " + member.getLabel());
        System.out.println("상품 가격 : " + price+"원");
        System.out.println("결제 금액 : " + member.getPayment(price)+"원");
    }
}
