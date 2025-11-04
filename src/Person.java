public class Person {
    private String name;
    private int age;

    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public int getAge(){
        return age;
    }
    public void setAge(int age){
        if (age <= 0 || age >= 100){
            System.err.println("неправильные данные");
            return;
        }
        this.age = age;
    }

    void introduce(){
        System.out.println(String.format(
                "Привет. Меня зовут %s, мне %d",
                name, age
        ));
    }

}
