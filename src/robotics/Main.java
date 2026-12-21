package robotics;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Team name: ");
        String name = input.nextLine();
        System.out.print("City: ");
        String city = input.nextLine();

        Team team = new Team(name, city, 1);
        team.addMember();
        System.out.println(team.getName() + " from " + team.getCity());
        System.out.println("Members: " + team.getMembers());

        Robot robot1 = new Robot();
        Robot robot2 = new Robot("Vector", 10, true);
        Robot robot3 = new Robot("Echo", 90, false);

        System.out.println(robot1.getName() + " inspected before: " + robot1.isInspected());
        robot1.setInspected(true);
        System.out.println(robot1.getName() + " inspected after: " + robot1.isInspected());

        Robot[] robots = {robot1, robot2, robot3};
        for (int i = 0; i < robots.length; i++) {
            System.out.println(robots[i].getName() + " ready: " + robots[i].isReady());
        }
        System.out.println("Total robots: " + Robot.getTotalRobots());

        if (team.hasEnoughMembers() && robot1.isReady()) {
            PracticeRound round = new PracticeRound();
            robot1.runRound();
            round.recordHit();
            System.out.println(round.getName() + " score: " + round.calculateScore());
            System.out.println(robot1.getName() + " battery: " + robot1.getBattery() + "%");
        }
        input.close();
    }
}
