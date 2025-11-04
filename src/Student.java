public class Student {
    private String name;
    private int age;
    private double grade;

    public Student(String name, int age, double grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 6 || age > 100) {
            System.err.println("неправильно указан возраст");
            return;
        }
        this.age = age;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        if (grade < 0 || grade > 5) {
            System.err.println("неправильно указана оценка");
            return;
        }
        this.grade = grade;
    }

    void getStudentInfo() {
        System.out.println(String.format(
                "Студент %s, Возраст: %s, Оцека: %f",
                name, age, grade
        ));
    }
}
