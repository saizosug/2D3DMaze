package ui;

import java.util.ArrayList;
import java.util.Scanner;

public class Maze {

    private int[][] mazeLv1;
    private int width;
    private int length;

    public Maze() {
        mazeLv1 = new int[][] {
                { 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 1, 1, 1, 1, 0 },
                { 0, 1, 1, 0, 0, 1, 0 },
                { 0, 1, 0, 0, 0, 1, 0 },
                { 0, 1, 1, 1, 0, 1, 0 },
                { 0, 0, 2, 0, 0, 3, 0 },
                { 0, 0, 0, 0, 0, 0, 0 }
        };
        width = 6;
        length = 6;
        mainCharacter();
    }

    public void mainCharacter() {
        Scanner scanner = new Scanner(System.in);
        while (!ifGoal()) {
            mazeGenerator();
            String direction = scanner.next();
            movement(direction);
        }
        scanner.close();
        System.out.println("You WIN!");
    }

    public void mazeGenerator() {
        ArrayList<Integer> row = new ArrayList<>();
        for (int y = 0; y <= length; y++) {
            for (int x = 0; x <= width; x++) {
                row.add(mazeLv1[y][x]);
            }
            System.out.println(row);
            row.clear();
        }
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
        mazeLv1[nextY][nextX] = 2;
        mazeLv1[curY][curX] = 1;
    }

    public boolean wallcheck2(int y, int x) {
        if (mazeLv1[y][x] == 0) {
            return false;
        } else if (mazeLv1[y][x] == 1) {
            return true;
        } else if (mazeLv1[y][x] == 3) {
            return true;
        }else {
            System.out.println("Error: No wall");
            return false;
        }
    }

    public int findYpos() {
        for (int y = 0; y <= length; y++) {
            for (int x = 0; x <= width; x++) {
                if (mazeLv1[y][x] == 2) {
                    return y;
                }
            }
        }
        System.out.println("Error: Can't find character");
        return 100;
    }

    public int findXpos() {
        for (int y = 0; y <= length; y++) {
            for (int x = 0; x <= width; x++) {
                if (mazeLv1[y][x] == 2) {
                    return x;
                }
            }
        }
        System.out.println("Error: Can't find character");
        return 100;
    }

    public int findGYpos() {
        for (int y = 0; y <= length; y++) {
            for (int x = 0; x <= width; x++) {
                if (mazeLv1[y][x] == 3) {
                    return y;
                }
            }
        }
        System.out.println("Error: Can't find Goal");
        return 100;
    }

    public int findGXpos() {
        for (int y = 0; y <= length; y++) {
            for (int x = 0; x <= width; x++) {
                if (mazeLv1[y][x] == 3) {
                    return x;
                }
            }
        }
        System.out.println("Error: Can't find Goal");
        return 100;
    }

    public boolean findGoal(){
        for (int y = 0; y <= length; y++) {
            for (int x = 0; x <= width; x++) {
                if (mazeLv1[y][x] == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean ifGoal() {
        if (!findGoal()) {
            return true;
        } else {
            return false;
        }
    }

}
