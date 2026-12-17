
public class Candidate {

    // Attributes
    private int candidateId;
    private String name;
    private int age;
    private double score;

    // Constructor
    public Candidate(int candidateId, String name,
                     int age, double score) {
        this.candidateId = candidateId;
        this.name = name;
        this.age = age;
        this.score = score;
    }

    // Getters
    public int getCandidateId() {
        return candidateId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getScore() {
        return score;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setScore(double score) {
        this.score = score;
    }

    // Method
    public void displayCandidate() {
        System.out.println("Candidate ID: " + candidateId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Score: " + score);
    }
}

