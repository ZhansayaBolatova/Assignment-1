
public class Question {

    private int questionId;
    private String questionText;
    private String correctAnswer;
    private int points;

    // Constructor
    public Question(int questionId, String questionText,
                    String correctAnswer, int points) {
        this.questionId = questionId;
        this.questionText = questionText;
        this.correctAnswer = correctAnswer;
        this.points = points;
    }

    // Getters
    public int getQuestionId() {
        return questionId;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public int getPoints() {
        return points;
    }

    // Setters
    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    // Method
    public void displayQuestion() {
        System.out.println("Question ID: " + questionId);
        System.out.println("Question: " + questionText);
        System.out.println("Points: " + points);
    }
}
