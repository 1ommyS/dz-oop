import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static void main(String[] args) {
        Person timur = new Person("Timur", 22);
        timur.introduce();
        Book don = new Book("Тихий Дон", "М.Шолохов", 1940);
        don.getBookInfo();
        Car bon = new Car("Renault", "Duster", 2023, 300000.25);
        bon.getCarDetails();
        Student pasha = new Student("Паша", 24, 4.89);
        pasha.getStudentInfo();
        Rectangle bro = new Rectangle(14.8, 7.7);
        bro.calculateArea();
        // StringBuilder
        //1
        Scanner sc = new Scanner(System.in);
/*        System.out.println("Введите число");
        int a = sc.nextInt();
        StringBuilder dz = new StringBuilder();
        for (int i = 1; i <= 10 ; i++) {
            int b = a*i;
            dz.append(a).append('*').append(i).append('=').append(b);
            System.out.println(dz);
            dz.setLength(0);
        }*/
        //2
        StringBuilder dz1 = new StringBuilder();
        for (int i = 1; i <= 100; i++) {
            dz1.append(i).append(" ");
            System.out.print(dz1);
            dz1.setLength(0);
        }
        //3
        System.out.println(" ");
        StringBuilder dz2 = new StringBuilder();
        String [] familii = {"Иванов", "Петров", "Сидоров"};
        for (int i = 0; i < familii.length; i++) {
            dz2.append(familii[i]);
            System.out.println(dz2);
            dz2.setLength(0);
        }
    }
}