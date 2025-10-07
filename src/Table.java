import java.lang.StringBuilder;

public class Table {

    public void table(int x) {
        StringBuilder stringBuilder = new StringBuilder();
        int count = 1;
        while (count < 10) {
            stringBuilder.append(x + " * " + count + " = ").append(x * count).append("\n");
            count++;
        }
        System.out.println(stringBuilder.toString());
    }

    public void table2(){
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 1; i <= 100; i++){
            stringBuilder.append(i + " ");
        }
        System.out.println(stringBuilder.toString());
    }


    public void table3(String [] student){
        StringBuilder stringBuilder = new StringBuilder();
        for (String name : student){
            stringBuilder.append(name + " ").append("\n");
        }
        System.out.println(stringBuilder.toString());
    }
}
