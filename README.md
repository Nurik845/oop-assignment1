# Assignment 1: FootballPlayer and Team

CS 2155 Object-Oriented Programming (Java) · Variant 8 · IT-2611

The program manages football players in a fixed-size array. It demonstrates
automatic IDs, validation, scoring, injury, recovery, add/find/remove operations,
the team's average rating, and a count of fit players.

## Run from the project directory

Use JDK 17 or later. No extra libraries or user input are needed.

```text
javac -d out FootballPlayer.java Team.java Main.java FootballPlayerTest.java
java -cp out Main
java -cp out FootballPlayerTest
```

In IntelliJ IDEA, open the extracted folder, select a JDK and run Main.java.
Then run FootballPlayerTest.java. There are 21 normal, boundary and invalid checks.

## Key choices

- A player's ID stays fixed; goal count and fitness change through behaviour methods.
- An injured player cannot score until recovery. Ratings are between 0 and 10.
- Removing a player shifts the following references left so the array has no gaps.
- An empty team has a mean rating and a fit-player count of zero.
- AI assistance is disclosed in the separate PDF report.
