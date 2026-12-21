package robotics;

public class PracticeRound {
    private String name;
    private int hits;
    private double pointsPerHit;

    public PracticeRound() {
        this("Target practice", 0, 2.5);
    }

    public PracticeRound(String name, int hits, double pointsPerHit) {
        this.name = name;
        this.hits = hits;
        this.pointsPerHit = pointsPerHit;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHits() {
        return hits;
    }

    public void setHits(int hits) {
        this.hits = hits;
    }

    public double getPointsPerHit() {
        return pointsPerHit;
    }

    public void setPointsPerHit(double pointsPerHit) {
        this.pointsPerHit = pointsPerHit;
    }

    public void recordHit() {
        hits++;
    }

    public double calculateScore() {
        return hits * pointsPerHit;
    }
}
