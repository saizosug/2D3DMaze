package ui;

import java.util.ArrayList;

public class Maze {

    private int[][] maze;

    public Maze() {
        maze = new int[][] {
            {0, 1, 1, 1, 1},
            {1, 1, 0, 0, 1},
            {1, 0, 0, 0, 1},
            {1, 1, 1, 0, 1},
            {0, 2, 0, 0, 1}
        };
        mazeGenerator();
    }


    public void mazeGenerator() {
        ArrayList<Integer> row = new ArrayList<>();
        for(int i = 0; i<=4 ;i++){
            for(int y = 0; y<=4; y++){
                row.add(maze[i][y]);
            }
            System.out.println(row);
            row.clear();
        }
        mainCharacter();
    }

    public void mainCharacter(){


    }

}
