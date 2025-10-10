//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    //Задача 1: Напишите программу, которая использует
    // StringBuilder для формирования строки,
    // представляющей таблицу умножения для числа
    // от 1 до 10.
    public static String multiplicationTable(int number) {
        StringBuilder table = new StringBuilder();

        table.append("Таблица умножения для числа").append(number).append(":\n");

        for (int i = 1; i <= 10; i++) {
            table.append(number).append(" * ").append(i).append(" = ").append(number * i).append("\n");
        }

        return table.toString();
    }

    public static String stringOfNumbers(int numb) {
        StringBuilder numberString = new StringBuilder();

        for (int i = 1; i <= numb; i++) {
            numberString.append(i);
        }

        return numberString.toString();
    }

    public static String listOfStudents(String students) {
        StringBuilder list = new StringBuilder();

        String[] surname = students.trim().replace(',', ' ').split("\\s+");


        for (int i = 0; i < surname.length; i++) {
            list.append(surname[i]).append("\n");
        }

        return list.toString();
    }

    public static void main(String[] args) {
        Person dinar = new Person("dinar", -1);

        dinar.introduce();

        System.out.println();

        Book norwegianWood = new Book("Норвежский лес", "Харуки Мураками", 1987);

        norwegianWood.getBookInfo();

        System.out.println();

        car porscheCayen = new car("порше", "КАЕН", 2010, 1000000);

        porscheCayen.getCarDetails();

        System.out.println(multiplicationTable(2));

        System.out.println(stringOfNumbers(10));

        System.out.println(listOfStudents("Иванов, Петров, Сидоров, Шарафутдинов, Березуцкий"));
    }
}