//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Задача 1
        StringBuilder multipluy =  new StringBuilder();
        int digit = 2;

        for (int i = 1; i <= 10; i++) {
            multipluy.
                    append(digit).
                    append(" * ").
                    append(i).
                    append(" = ").
                    append(digit * i).append("\n");


        }
        System.out.println(multipluy.toString());

        //Задача 2
        StringBuilder digits = new StringBuilder();

        for (int i = 1; i <= 100; i++) {
            digits.
                    append(i + " ");
        }
        digits.append("\n");
        System.out.println(digits.toString());

        //Задача 3
        StringBuilder name = new StringBuilder();
        String[] students = new String[] {"Иванов", "Петров",  "Сидоров"};

        for (String student : students) {
            name.append(student).append("\n");
        }
        System.out.println(name.toString());


    }
}
