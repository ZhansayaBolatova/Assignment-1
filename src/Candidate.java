public class Candidate {
    private int id;
    private String name;
    private int score;

    public Candidate() {
    }

    public Candidate(int id, String name) {
        this.id = id;
        this.name = name;
        this.score = 0;
    }

    public void addScore(int points) {
        score = score + points;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public String toString() {
        return "Candidate " + id + ": " + name + ", score = " + score;
    }
}
