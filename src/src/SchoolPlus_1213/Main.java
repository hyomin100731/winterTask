package SchoolPlus_1213;

import java.util.ArrayList;
import java.util.Scanner;

class Person{
    private String name;
    private int age;

    public Person(String name,int age){
        this.name = name;
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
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

    public int getGrade() {
        return grade;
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
        int gradeSum = 0;
        int ageSum = 0;

        while (true) {

            System.out.print("구분(S : Student, T : Teacher) : ");
            String type = sc.nextLine();

            try {
                if (type.equals("S")) {

                    System.out.print("이름 : ");
                    String name = sc.nextLine();

                    boolean duplicate = false;

                    for (Person person : list) {
                        if (person.getName().equals(name)) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (duplicate) {
                        System.out.println("이미 등록된 이름입니다.");
                        continue;
                    }

                    System.out.print("나이 : ");
                    int age = Integer.parseInt(sc.nextLine());

                    System.out.print("학년 : ");
                    int grade = Integer.parseInt(sc.nextLine());

                    list.add(new Student(name, age, grade));

                    studentCount++;
                    gradeSum += grade;

                } else if (type.equals("T")) {

                    System.out.print("이름 : ");
                    String name = sc.nextLine();

                    boolean duplicate = false;

                    for (Person person : list) {
                        if (person.getName().equals(name)) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (duplicate) {
                        System.out.println("이미 등록된 이름입니다.");
                        continue;
                    }

                    System.out.print("나이 : ");
                    int age = Integer.parseInt(sc.nextLine());

                    System.out.print("담당 과목 : ");
                    String subject = sc.nextLine();

                    list.add(new Teacher(name, age, subject));

                    teacherCount++;
                    ageSum += age;

                } else {
                    break;
                }

            } catch (NumberFormatException e) {
                System.out.println("나이와 학년은 숫자로 입력하세요.");
                return;
            }
        }

        System.out.println("<<등록 목록>>");

        // 교사 먼저 출력
        for (Person person : list) {
            if (person instanceof Teacher) {
                person.printInfo();
            }
        }

        // 학생 나중에 출력
        for (Person person : list) {
            if (person instanceof Student) {
                person.printInfo();
            }
        }

        System.out.println("<<통계>>");
        System.out.println("총 : " + (studentCount + teacherCount) + "명");
        System.out.println("학생 : " + studentCount + "명");
        System.out.println("교사 : " + teacherCount + "명");

        double gradeAvg = 0;
        double ageAvg = 0;

        if (studentCount > 0) {
            gradeAvg = (double) gradeSum / studentCount;
        }

        if (teacherCount > 0) {
            ageAvg = (double) ageSum / teacherCount;
        }

        System.out.printf("학생 평균 학년 : %.1f%n", gradeAvg);
        System.out.printf("교사 평균 나이 : %.1f%n", ageAvg);
    }
}