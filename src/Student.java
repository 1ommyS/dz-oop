public class Student {
    private String name;
    private int age;
    private double grade;

    public Student(int age, double grade, String name) {
        this.age = age;
        this.grade = grade;
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public String getStudentInfo(){
        return String.format("Студент %s, возраст: %d, оценка: %.2f",getName(),getAge(),getGrade());
    }
}
