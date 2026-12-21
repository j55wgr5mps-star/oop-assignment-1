package robotics;

public final class Team {
    private static final int MIN_MEMBERS = 2;

    private String name;
    private String city;
    private int memberCount;

    public Team() {
        this("Orbit", "Astana", 1);
    }

    public Team(String name, String city, int memberCount) {
        this.setName(name);
        this.setCity(city);
        this.setMemberCount(memberCount);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Team name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        if (city == null || city.trim().isEmpty()) {
            throw new IllegalArgumentException("City cannot be empty.");
        }
        this.city = city.trim();
    }

    public int getMemberCount() {
        return memberCount;
    }

    public void setMemberCount(int memberCount) {
        if (memberCount < 0) {
            throw new IllegalArgumentException("Member count cannot be negative.");
        }
        this.memberCount = memberCount;
    }

    public void addMember() {
        this.memberCount++;
    }

    public boolean hasEnoughMembers() {
        return memberCount >= MIN_MEMBERS;
    }

    // The array lists the robots in the team's order of preference.
    public Robot selectRobot(Robot[] robots) {
        if (!hasEnoughMembers()) {
            return null;
        }
        for (Robot robot : robots) {
            if (robot != null && robot.isReady()) {
                return robot;
            }
        }
        return null;
    }
}
