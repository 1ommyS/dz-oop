//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Person abd = new Person("Abdullah", 22);
        abd.introduce();

        Book book = new Book("Книга", "я Автор", 1940);
        book.getBookInfo();

        Car car = new Car("machine", "model", 2020, 1900000.40);
        car.getCarDetails();

        Student roma = new Student("roma", 19, 4.89);
        roma.getStudentInfo();

        Rectangle prm = new Rectangle(15.2, 7.7);
        prm.calculateArea();
    }
}