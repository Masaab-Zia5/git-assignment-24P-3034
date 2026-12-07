public class GradeTracker {
    public static void main(String[] args) {
        Student s1 = new Student("Ali", 1, 85);
        Student s2 = new Student("Ahmed", 2, 90);
        Student s3 = new Student("Sara", 3, 95);

        System.out.println(s1.name + " Average: " + s1.average());
        System.out.println(s2.name + " Average: " + s2.average());
        System.out.println(s3.name + " Average: " + s3.average());
    }
}
