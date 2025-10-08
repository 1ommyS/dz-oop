
public class Main {
    public static void main(String[] args) {

//Задача 1: Создайте класс Person, который будет содержать следующие поля:
        Person liza = new Person("Елизавета", 30);
        liza.introduse();
        Book book1 = new Book("Buuuu", "Barabashka", 1928);
        book1.getBookInfo();
        Car car1 = new Car("BMW", "THE BEST", 2032, 22.1);
        System.out.println(car1.getCarDetails());
        Student student1 = new Student("Варвара", 18, 4.5);
        System.out.println(student1.getStudentInfo());
        Rectangle rectangle1 = new Rectangle(3.4, 1.3);
        System.out.println(rectangle1.calculateArea());

        //Задачи на StringBuilder:
        StringBuilder sb = new StringBuilder();
        //Задача 1:
        int a = 2;
        int res = 0;
        for (int i = 1; i <= 10; i++) {
            res = a * i;
            sb.append(a).append(" * ").append(i).append(" = ").append(res).append("\n");

        }
        System.out.println(sb.toString());

        //Задача 2:
        for (int i = 1; i < 101; i++) {
            sb.append(i).append(" ");
        }
        System.out.println(sb.toString());

        //Задача 3:

        String[] students = {"Иванов", "Петров", "Сидоров", "Исакова" };
        for (String student : students) {
            sb.append("\n").append(student);
        }
        System.out.println(sb.toString());


    }


}
