public class Student {
    String name;
    int age;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Student(String name, int age ) {
        this.age = age;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name=" + name +
                ", age='" + age + '\'' +
                '}';
    }

    public Student(String str) {
        String[] student = str.split(",");
        this.name = student[0];
        this.age = Integer.parseInt(student[1]);
    }
}
