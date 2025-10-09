//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    //    Задачи на StringBuilder:
    //    Задача 1
    public static String createMultiplicationTable(int number) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i <= 10; i++) {

            int result = number * i;
            sb.append(number)
                    .append(" * ")
                    .append(i)
                    .append(" = ")
                    .append(result)
                    .append("\n");
        }
        return sb.toString();
    }

//    Задача 2
    public static String createAllNumber() {
        StringBuilder sb = new StringBuilder();
        int maxNum = 100;
        for (int i = 0; i <= maxNum; i++) {
            if (i < maxNum) {
                sb.append(i + ", ");
            }  else {
                sb.append(i);
            }
        }
        return sb.toString();
    }

//    Задача 3
    public static String joinName(String[] names) {
        StringBuilder sb = new StringBuilder();

        for (String name : names) {
            sb.append(name);
            sb.append("\n");
        }

        return sb.toString();
    }


    public static void main(String[] args) {
        Person igor = new Person("Igor", 24);
        igor.introduce();
        System.out.println();

        Book skazka = new Book("Сказки", "Пушкин", 1800);
        skazka.getBookInfo();
        System.out.println();

        Car lada = new Car("Lada", "Niva", 2025, 1000);
        lada.getCarDetails();
        System.out.println();

        Student oleg = new Student("Oleg", 28 , 5.0);
        oleg.getStudentInfo();
        System.out.println();

        Rectangle area = new Rectangle(5, 5);
        area.calculateArea();


        //1
        System.out.println(createMultiplicationTable(4));

        //2
        System.out.println(createAllNumber());

        //3
        String[] students = {"Иванов", "Петров", "Сидоров", "Кузнецов", "Смирнов"};
        System.out.println(joinName(students));
    }
}