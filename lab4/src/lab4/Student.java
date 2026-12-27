package lab4;

/**
 * Студент — пример реализации Сравнимого.
 * Сравнение по оценке (для демонстрации интерфейса 1.3).
 */
public class Student implements Comparable<Student> {

    private String name;
    private int grade;
    private int age;

    public Student(String name, int grade, int age) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        this.name = name.trim();
        this.grade = grade;
        this.age = age;
    }

    @Override
    public int compare(Student other) {
        if (other == null) {
            throw new IllegalArgumentException("Сравниваемый студент не может быть null");
        }
        // больше оценка → 1, равны → 0, меньше → -1
        return Integer.compare(this.grade, other.grade);
    }

    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return name + " (оценка: " + grade + ", возраст: " + age + ")";
    }
}
