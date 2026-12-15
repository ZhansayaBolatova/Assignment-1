public class Question {
    private int id;
    private String text;
    private int points;
    private String correctAnswer;

    public Question() {
    }

    public Question(int id, String text, int points, String correctAnswer) {
        this.id = id;
        this.text = text;
        this.points = points;
        this.correctAnswer = correctAnswer;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    public boolean isAnswerCorrect(String answer) {
        return correctAnswer != null && correctAnswer.equalsIgnoreCase(answer);
    }

    @Override
    public String toString() {
        return "Question #" + id + ": " + text + " (" + points + " pts)";
    }
}