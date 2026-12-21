package robotics;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("ROBOTICS PRACTICE");
        Robot primary;
        try (Scanner input = new Scanner(System.in)) {
            primary = readRobot(input);
        }
        if (primary == null) {
            System.out.println("Input ended before setup was complete.");
            return;
        }

        System.out.println("\n1. Robot inspection");
        System.out.print("Before: ");
        printRobot(primary);
        primary.setInspected(true);
        System.out.print("After:  ");
        printRobot(primary);

        Team team = new Team();
        System.out.println("\n2. Team registration");
        printTeam(team);
        team.addMember();
        printTeam(team);

        Robot[] robots = {
            primary,
            new Robot("Vector", 65, true),
            new Robot("Echo", 95, false)
        };

        System.out.println("\n3. Available robots");
        for (Robot robot : robots) {
            printRobot(robot);
        }
        System.out.println("Robots created: " + Robot.getTotalRobots());

        Robot selected = team.selectRobot(robots);
        if (selected == null) {
            System.out.println("The team cannot start a round.");
            return;
        }

        PracticeRound round = new PracticeRound("Target practice", 2.5, 0);
        System.out.println("\n4. " + round.getName());
        System.out.println("Selected robot: " + selected.getName());
        System.out.println("Points per hit: " + round.getPointsPerHit());
        selected.runRound();
        for (int i = 0; i < 3; i++) {
            round.recordHit();
            System.out.println("Hit " + round.getHits() + " | Score: " + round.calculateScore());
        }
        System.out.print("After the round: ");
        printRobot(selected);
    }

    private static Robot readRobot(Scanner input) {
        Robot robot = new Robot();
        System.out.print("Robot name (Enter for " + robot.getName() + "): ");
        if (!input.hasNextLine()) {
            return null;
        }
        String name = input.nextLine().trim();
        if (!name.isEmpty()) {
            robot.setName(name);
        }

        while (true) {
            System.out.print("Battery level (0-100): ");
            if (!input.hasNextLine()) {
                return null;
            }
            try {
                robot.setBatteryLevel(Integer.parseInt(input.nextLine().trim()));
                return robot;
            } catch (NumberFormatException e) {
                System.out.println("Enter a whole number.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void printRobot(Robot robot) {
        System.out.printf("%s | Battery: %d%% | Inspected: %b | Ready: %b%n",
                robot.getName(), robot.getBatteryLevel(), robot.isInspected(), robot.isReady());
    }

    private static void printTeam(Team team) {
        System.out.printf("%s (%s) | Members: %d | Enough members: %b%n",
                team.getName(), team.getCity(), team.getMemberCount(), team.hasEnoughMembers());
    }
}
