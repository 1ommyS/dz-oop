public class Osn {
    public static void main(String[] args) {

        Main main = new Main("Сергей", 30);
        main.introduce();

        System.out.println();

        Book book = new Book("Java", "Ivan Berezutskiy", 25);
        System.out.println(book.getBookInfo());

        Car car = new Car("Жигули", "ВАЗ2001", 2025, 175000);
        System.out.println(car.getCarDetails());

        Student student = new Student(25, 5, "Виниамин");
        System.out.println(student.getStudentInfo());

        Rectangle rectangle = new Rectangle(10, 5);
        System.out.println(rectangle.calculateArea());

        Table table = new Table();
        table.table(2);
        table.table2();
        String [] stud = {"Аркаша","Виталик","Кеша"};
        table.table3(stud);

    }
}
