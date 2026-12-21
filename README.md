# Robotics practice

Java OOP Assignment 1. Classes, objects and encapsulation

A robotics team inspects its primary robot, adds a second member and selects a robot for target practice. A round uses 20 percentage points of battery charge. Each of the three simulated hits earns 2.5 points.

## Run the program

Use a JDK. The project was tested with OpenJDK 21 and has no external dependencies.

From the project root, run the following commands in a terminal.

```sh
mkdir out
javac -encoding UTF-8 -d out -sourcepath src src/robotics/Main.java
java -cp out robotics.Main
```

In IntelliJ IDEA, open the project folder, select a JDK and mark `src` as the Sources Root if necessary. Run `robotics.Main`.

Enter a robot name and press Enter. Leave the name blank to use `Pioneer`. Then enter a whole number from 0 to 100 for the battery level. The program asks again if the value is invalid.

## Try two runs

The team needs at least two members. It chooses the first inspected robot with at least 20% charge in the array. The second robot, Vector, has passed inspection. The third robot, Echo, has 95% charge but has yet to pass inspection.

| Name | Initial charge | Selected robot | Charge after the round | Final score |
| --- | ---: | --- | ---: | ---: |
| Aru | 20% | Aru | 0% | 7.5 |
| Aru | 19% | Vector | 45% | 7.5 |

## Code structure

All four files are in the `robotics` package.

| Class | Responsibility |
| --- | --- |
| [Robot](src/robotics/Robot.java) | Validates the battery level, checks readiness, spends charge and counts created robots. |
| [Team](src/robotics/Team.java) | Tracks the team roster size and selects the first eligible robot. |
| [PracticeRound](src/robotics/PracticeRound.java) | Records hits and calculates the score. |
| [Main](src/robotics/Main.java) | Reads input with Scanner, displays changes and runs the demonstration. |

Each domain class has private fields, public getters and setters, a no-argument constructor and a constructor that accepts all instance values. The no-argument constructor delegates to the other constructor with `this(...)`. Both creation paths use the same validation rules.
