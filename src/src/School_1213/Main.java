package School_1213;

import java.util.ArrayList;
import java.util.Scanner;

class Person{
    private String name;
    private int age;

    public Person(String name,int age){
        this.name = name;
        this.age = age;
    }
    public void printInfo(){
        System.out.print("이름 : "+name);
        System.out.println("("+age+"세)");
    }
}

class Student extends Person{
    private int grade;

    public Student(String name,int age, int grade){
        super(name,age);
        this.grade=grade;
    }

    public void printInfo(){
        System.out.println("<<STUDENT>>");
        super.printInfo();
        System.out.println("학년 : "+grade+"학년");
    }
}
class Teacher extends Person{
    private String subject;

    public Teacher(String name,int age,String subject){
        super(name,age);
        this.subject = subject;
    }
    public void printInfo(){
        System.out.println("<<Teacher>>");
        super.printInfo();
        System.out.println("담당 과목 : "+subject);
    }
}
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Person> list = new ArrayList<>();

        int studentCount = 0;
        int teacherCount = 0;

        while (true) {

            System.out.print("구분(S : Student, T : Teacher) : ");
            String type = sc.nextLine();

            if (type.equals("S")) {

                System.out.print("이름 : ");
                String name = sc.nextLine();

                System.out.print("나이 : ");
                int age = sc.nextInt();

                System.out.print("학년 : ");
                int grade = sc.nextInt();
                sc.nextLine();

                list.add(new Student(name, age, grade));
                studentCount++;

            } else if (type.equals("T")) {

                System.out.print("이름 : ");
                String name = sc.nextLine();

                System.out.print("나이 : ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("담당 과목 : ");
                String subject = sc.nextLine();

                list.add(new Teacher(name, age, subject));
                teacherCount++;

            } else {
                break;
            }
        }

        System.out.println("<<등록 목록>>");

        for (Person person : list) {
            person.printInfo();
        }

        System.out.println("<<통계>>");
        System.out.println("총 : "+(studentCount+teacherCount)+"명");
        System.out.println("학생 : " + studentCount + "명");
        System.out.println("교사 : " + teacherCount + "명");
    }
}