
public class Exam {

    // Attributes
    private int examId;
    private String examTitle;
    private int duration;
    private int numberOfQuestions;

    // Constructor
    public Exam(int examId, String examTitle,
                int duration, int numberOfQuestions) {
        this.examId = examId;
        this.examTitle = examTitle;
        this.duration = duration;
        this.numberOfQuestions = numberOfQuestions;
    }

    // Getters
    public int getExamId() {
        return examId;
    }

    public String getExamTitle() {
        return examTitle;
    }

    public int getDuration() {
        return duration;
    }

    public int getNumberOfQuestions() {
        return numberOfQuestions;
    }

    // Setters
    public void setExamTitle(String examTitle) {
        this.examTitle = examTitle;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void setNumberOfQuestions(int numberOfQuestions) {
        this.numberOfQuestions = numberOfQuestions;
    }

    // Method
    public void displayExam() {
        System.out.println("Exam ID: " + examId);
        System.out.println("Exam title: " + examTitle);
        System.out.println("Duration: " + duration + " minutes");
        System.out.println("Number of questions: " + numberOfQuestions);
    }
}
