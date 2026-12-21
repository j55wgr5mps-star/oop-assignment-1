package robotics;

public final class PracticeRound {
    private String name;
    private double pointsPerHit;
    private int hits;

    public PracticeRound() {
        this("Target practice", 2.5, 0);
    }

    public PracticeRound(String name, double pointsPerHit, int hits) {
        this.setName(name);
        this.setPointsPerHit(pointsPerHit);
        this.setHits(hits);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Round name cannot be empty.");
        }
        this.name = name.trim();
    }

    public double getPointsPerHit() {
        return pointsPerHit;
    }

    public void setPointsPerHit(double pointsPerHit) {
        if (!Double.isFinite(pointsPerHit) || pointsPerHit <= 0) {
            throw new IllegalArgumentException("Points per hit must be a positive number.");
        }
        this.pointsPerHit = pointsPerHit;
    }

    public int getHits() {
        return hits;
    }

    public void setHits(int hits) {
        if (hits < 0) {
            throw new IllegalArgumentException("Hit count cannot be negative.");
        }
        this.hits = hits;
    }

    public void recordHit() {
        this.hits++;
    }

    public double calculateScore() {
        return hits * pointsPerHit;
    }
}
