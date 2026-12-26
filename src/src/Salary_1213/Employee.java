package Salary_1213;

public class Employee {
     private String name;
     private int basicSalary;

      Employee(String name, int basicSalary){
          this.name  = name;
          this.basicSalary = basicSalary;
      }

      public int getSalary(){
          return basicSalary;
      }

      public void printInfo(){
          System.out.println("직원명 : "+ name+"\n기본급 : "+basicSalary+"원");
      }

}
