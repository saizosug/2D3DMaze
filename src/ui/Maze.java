package ui;

import java.util.ArrayList;
import java.util.Scanner;

public class Maze {

    private int[][] maze;

    public Maze() {
        maze = new int[][] {
                { 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 1, 1, 1, 1, 0 },
                { 0, 1, 1, 0, 0, 1, 0 },
                { 0, 1, 0, 0, 0, 1, 0 },
                { 0, 1, 1, 1, 0, 1, 0 },
                { 0, 0, 2, 0, 0, 3, 0 },
                { 0, 0, 0, 0, 0, 0, 0 }
        };
        mazeGenerator();
    }

    public void mazeGenerator() {
        ArrayList<Integer> row = new ArrayList<>();
        for (int y = 0; y <= 6; y++) {
            for (int x = 0; x <= 6; x++) {
                row.add(maze[y][x]);
            }
            System.out.println(row);
            row.clear();
        }
        mainCharacter();
    }

    public void mainCharacter() {
        Scanner scanner = new Scanner(System.in);
        int x = findYpos();
        int y = findXpos();
        String direction = scanner.next();
        movement(direction);
        if (!ifGoal()) {
            mazeGenerator();
        }
        System.out.println("You WIN!");
    }

    public void movement(String direction) {

        if (direction.equals("w")) {
            if (wallCheck("up")) {
                changePos(findYpos() - 1, findXpos(), findYpos(), findXpos());
            }
        } else if (direction.equals("a")) {
            if (wallCheck("left")) {
                changePos(findYpos(), findXpos() - 1, findYpos(), findXpos());
            }
        } else if (direction.equals("d")) {
            if (wallCheck("right")) {
                changePos(findYpos(), findXpos() + 1, findYpos(), findXpos());
            }
        } else if (direction.equals("s")) {
            if (wallCheck("down")) {
                changePos(findYpos() + 1, findXpos(), findYpos(), findXpos());
            }
        } else {

        }
    }

    public boolean wallCheck(String direction) {
        if (direction.equals("up")) {
            return wallcheck2(findYpos() - 1, findXpos());
        } else if (direction.equals("left")) {
            return wallcheck2(findYpos(), findXpos() - 1);
        } else if (direction.equals("down")) {
            return wallcheck2(findYpos() + 1, findXpos());
        } else if (direction.equals("right")) {
            return wallcheck2(findYpos(), findXpos() + 1);
        }
        return false;

    }

    public void changePos(int nextY, int nextX, int curY, int curX) {
        maze[nextY][nextX] = 2;
        maze[curY][curX] = 1;
    }

    public boolean wallcheck2(int y, int x) {
        if (maze[y][x] == 0) {
            return false;
        } else if (maze[y][x] == 1) {
            return true;
        } else {
            System.out.println("Error: No wall");
            return false;
        }
    }

    public int findYpos() {
        for (int y = 0; y <= 6; y++) {
            for (int x = 0; x <= 6; x++) {
                if (maze[y][x] == 2) {
                    return y;
                }
            }
        }
        System.out.println("Error: Can't find character");
        return 100;
    }

    public int findXpos() {
        for (int y = 0; y <= 6; y++) {
            for (int x = 0; x <= 6; x++) {
                if (maze[y][x] == 2) {
                    return x;
                }
            }
        }
        System.out.println("Error: Can't find character");
        return 100;
    }

    public int findGYpos() {
        for (int y = 0; y <= 6; y++) {
            for (int x = 0; x <= 6; x++) {
                if (maze[y][x] == 3) {
                    return y;
                }
            }
        }
        System.out.println("Error: Can't find Goal");
        return 100;
    }

    public int findGXpos() {
        for (int y = 0; y <= 6; y++) {
            for (int x = 0; x <= 6; x++) {
                if (maze[y][x] == 3) {
                    return x;
                }
            }
        }
        System.out.println("Error: Can't find Goal");
        return 100;
    }

    public boolean ifGoal() {
        if (findGXpos() == findXpos() && findGYpos() == findYpos()) {
            return true;
        } else {
            return false;
        }
    }

}
