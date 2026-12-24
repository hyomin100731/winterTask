package Zoo_1213;

public class main {
    public static void main(String[] args) {
        Animal [] animals = new Animal[5];
         animals[0]= new Dog("바둑이");
         animals[1]= new Cat ("나비");
         animals[2]= new Dog("누렁이");
         animals[3]= new Dog("흰둥이");
         animals[4]= new Cat("노랑이");

        System.out.println("<<동물 소리>>");
        for (Animal animal : animals) {
            System.out.print(animal.getName()+" : ");
            animal.sound();
        }
    }
}
