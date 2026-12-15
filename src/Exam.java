public class Exam {
    private String title;
    private int maxScore;
    private int passScore;

    public Exam() {
    }

    public Exam(String title, int maxScore, int passScore) {
        this.title = title;
        this.maxScore = maxScore;
        this.passScore = passScore;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getMaxScore() {
        return maxScore;
    }

    public void setMaxScore(int maxScore) {
        this.maxScore = maxScore;
    }

    public int getPassScore() {
        return passScore;
    }

    public void setPassScore(int passScore) {
        this.passScore = passScore;
    }

    public boolean hasPassed(Candidate candidate) {
        return candidate.getScore() >= passScore;
    }

    @Override
    public String toString() {
        return "Exam: " + title + " [max: " + maxScore + ", pass: " + passScore + "]";
    }
}