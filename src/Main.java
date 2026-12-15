public class Main {
    public static void main(String[] args) {
        Question q1 = new Question(1, "Which keyword creates an object in Java?", 2, "new");
        Question q2 = new Question(2, "What is the method called when an object is created?", 3, "constructor");
        Question q3 = new Question(1, "Which keyword creates an object in Java?", 2, "new");

        Exam exam1 = new Exam("Java OOP Basics", 30, 5);
        Exam exam2 = new Exam("Java Advanced", 45, 10);

        System.out.println(q1);
        System.out.println(q2);
        System.out.println(q3);
        System.out.println(exam1);
        System.out.println(exam2);

        System.out.println("q1 == q2: " + (q1 == q2));
        System.out.println("q1 == q3: " + (q1 == q3));
        System.out.println("q1.equals(q3): " + q1.equals(q3));
        System.out.println("exam1.equals(exam2): " + exam1.equals(exam2));
    }
}