package robotics;

public class Robot {
    private String name;
    private int battery;
    private boolean inspected;
    private static int totalRobots = 0;

    public Robot() {
        this("Aru", 60, false);
    }

    public Robot(String name, int battery, boolean inspected) {
        this.name = name;
        setBattery(battery);
        this.inspected = inspected;
        totalRobots++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBattery() {
        return battery;
    }

    public void setBattery(int battery) {
        if (battery >= 0 && battery <= 100) {
            this.battery = battery;
        }
    }

    public boolean isInspected() {
        return inspected;
    }

    public void setInspected(boolean inspected) {
        this.inspected = inspected;
    }

    public boolean isReady() {
        return inspected && battery >= 20;
    }

    public void runRound() {
        if (isReady()) {
            battery -= 20;
        }
    }

    public static int getTotalRobots() {
        return totalRobots;
    }
}
