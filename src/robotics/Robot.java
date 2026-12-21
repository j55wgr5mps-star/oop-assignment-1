package robotics;

public final class Robot {
    private static final int ROUND_COST = 20;
    private static int totalRobots = 0;

    private String name;
    private int batteryLevel;
    private boolean inspected;

    public Robot() {
        this("Pioneer", 100, false);
    }

    public Robot(String name, int batteryLevel, boolean inspected) {
        this.setName(name);
        this.setBatteryLevel(batteryLevel);
        this.setInspected(inspected);
        totalRobots++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Robot name cannot be empty.");
        }
        this.name = name.trim();
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }

    public void setBatteryLevel(int batteryLevel) {
        if (batteryLevel < 0 || batteryLevel > 100) {
            throw new IllegalArgumentException("Battery level must be between 0 and 100.");
        }
        this.batteryLevel = batteryLevel;
    }

    public boolean isInspected() {
        return inspected;
    }

    public void setInspected(boolean inspected) {
        this.inspected = inspected;
    }

    public boolean isReady() {
        return inspected && batteryLevel >= ROUND_COST;
    }

    public void runRound() {
        if (!isReady()) {
            throw new IllegalStateException("This robot is not ready for a round.");
        }
        this.batteryLevel -= ROUND_COST;
    }

    public static int getTotalRobots() {
        return totalRobots;
    }
}
