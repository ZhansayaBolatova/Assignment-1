
public class Main {

    public static void main(String[] args) {

        // Creating Question objects
        Question q1 = new Question(
                1, "What is Java?", "Programming language", 5
        );

        Question q2 = new Question(
                2, "What keyword creates an object?",
                "new", 5
        );

        // Creating Candidate objects
        Candidate c1 = new Candidate(101, "Alex", 19, 85.5);
        Candidate c2 = new Candidate(102, "Daniel", 20, 92.0);

        // Creating Exam objects
        Exam exam1 = new Exam(1, "Java Fundamentals", 60, 20);
        Exam exam2 = new Exam(2, "OOP Examination", 90, 30);


        // Displaying questions
        System.out.println("===== QUESTIONS =====");
        q1.displayQuestion();
        System.out.println();
        q2.displayQuestion();


        // Displaying candidates
        System.out.println("\n===== CANDIDATES =====");
        c1.displayCandidate();
        System.out.println();
        c2.displayCandidate();


        // Displaying exams
        System.out.println("\n===== EXAMS =====");
        exam1.displayExam();
        System.out.println();
        exam2.displayExam();


        // Comparing candidates
        System.out.println("\n===== COMPARISON =====");

        if (c1.getScore() > c2.getScore()) {
            System.out.println(c1.getName() + " has a higher score.");
        } else if (c1.getScore() < c2.getScore()) {
            System.out.println(c2.getName() + " has a higher score.");
        } else {
            System.out.println("Both candidates have equal scores.");
        }


        // Comparing questions
        if (q1.getPoints() == q2.getPoints()) {
            System.out.println("Both questions have equal points.");
        } else {
            System.out.println("Questions have different points.");
        }


        // Comparing exams
        if (exam1.getDuration() > exam2.getDuration()) {
            System.out.println("Exam 1 has a longer duration.");
        } else if (exam1.getDuration() < exam2.getDuration()) {
            System.out.println("Exam 2 has a longer duration.");
        } else {
            System.out.println("Both exams have equal duration.");
        }
    }
}

void main() {
}
