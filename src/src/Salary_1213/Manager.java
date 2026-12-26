package Salary_1213;

public class Manager extends Employee{
    private int salesCount;
    private int bonusRate;

    Manager(String name,int basicSalary,int salesCount,int bonusRate){
        super(name, basicSalary);
        this.salesCount=salesCount;
        this.bonusRate=bonusRate;
    }

    @Override
    public int getSalary() {
        return (super.getSalary()+salesCount*10000)+(super.getSalary()+salesCount*10000)*bonusRate/100;
    }

    @Override
    public void printInfo() {
        System.out.println("<<월 급여액>>");
        super.printInfo();
        System.out.println("영업건수 : "+salesCount+"건");
        System.out.println("보너스율 : "+bonusRate+"%");
        System.out.println("월 급여액 : "+getSalary()+"원");
    }
}
