package turtle;

import static turtle.Directions.*;

public class Turtle {
    public static final int FLOOR_SIZE = 20;

    private boolean penIsUp = true;
    private TurtlePosition position;
    private Directions currentDirection;
    private final char[][] floor = new char[FLOOR_SIZE][FLOOR_SIZE];

    public Turtle(){
        position = new TurtlePosition();
        currentDirection = EAST;
        for (int row = 0; row < FLOOR_SIZE; row++) {
            for (int column = 0; column < FLOOR_SIZE; column++) {
                floor[row][column] = ' ';
            }
        }
    }

    public TurtlePosition getPosition() {
        return position;
    }

    public Directions getCurrentDirection() {
        return currentDirection;
    }

    public boolean penIsUp(){
        return penIsUp;
    }

    public void movePenDown(){
        penIsUp = false;
    }

    public void movePenUp(){
        penIsUp  = true;
    }

    public void turnRight(){
        currentDirection = currentDirection.getRight();
    }

    public void turnLeft(){
        currentDirection = currentDirection.getLeft();
    }

    public void moveForward(int steps) {
        if (steps < 0) {
            throw new IllegalArgumentException("Steps cannot be negative");
        }

        int row = position.getRowPosition();
        int column = position.getColumnPosition();
        for (int step = 0; step < steps; step++) {
            switch (currentDirection) {
                case EAST -> column++;
                case WEST -> column--;
                // Rows increase northward to match the position convention used by this project.
                case NORTH -> row++;
                case SOUTH -> row--;
            }
            if (row < 0 || row >= FLOOR_SIZE || column < 0 || column >= FLOOR_SIZE) {
                throw new IllegalArgumentException("The turtle cannot move outside the floor");
            }
        }

        if (!penIsUp) {
            row = position.getRowPosition();
            column = position.getColumnPosition();
            floor[row][column] = '*';
            for (int step = 0; step < steps; step++) {
                switch (currentDirection) {
                    case EAST -> column++;
                    case WEST -> column--;
                    case NORTH -> row++;
                    case SOUTH -> row--;
                }
                floor[row][column] = '*';
            }
        }

        switch (currentDirection) {
            case EAST -> position.increaseColumnBy(steps);
            case WEST -> position.decreaseColumnBy(steps);
            case NORTH -> position.increaseRowBy(steps);
            case SOUTH -> position.decreaseRowBy(steps);
        }
    }

    public char getFloorSpace(int row, int column) {
        if (row < 0 || row >= FLOOR_SIZE || column < 0 || column >= FLOOR_SIZE) {
            throw new IllegalArgumentException("The specified floor position is out of bounds");
        }
        return floor[row][column];
    }

    public String getDrawing() {
        StringBuilder drawing = new StringBuilder();
        for (int row = FLOOR_SIZE - 1; row >= 0; row--) {
            for (int column = 0; column < FLOOR_SIZE; column++) {
                drawing.append(floor[row][column]);
            }
            if (row > 0) drawing.append(System.lineSeparator());
        }
        return drawing.toString();
    }
}
