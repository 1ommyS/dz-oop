import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Person timofey = new Person("Timofey", 19);
       /* timofey.setAge(sc.nextInt());
        timofey.setName(sc.nextLine());*/
        timofey.introduce();

        Book bethoven = new Book("Бетховен", "Роберт Тайн", 2007);

        bethoven.getBookInfo();

        Car audi = new Car("Audi", "RS7", 2025, 17000000);

        audi.getCarDetails();

        Student den = new Student("Den", 19, 3.7);

        den.getStudentInfo();

        Rectangle rectangle = new Rectangle(45.64, 235.523);

        System.out.println("Площадь: " + rectangle.calculateArea());




    }
}