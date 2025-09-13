import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class FloodIt extends Drawing {
    public static void main(String[] args) {
        Runner.project = new FloodIt();
        Runner.project.drawGrid = drawGrid;
        Runner.project.directions = directions;
        Runner.project.windowTitle = windowTitle;
        Runner.main();
    }
    //true is with grid, false is no grid
    static boolean drawGrid = true;
    //Change the strings in the the array to display your directions for your project
    static String[] directions = {"a","b","c","d","e"};
    static String windowTitle = "Flood it";
    
    //Global Variables go here
    int squareWidth = 20;
    int numOfRows = 16;
    Square[][] board = new Square[numOfRows][numOfRows];
    Color[] colors = {Color.YELLOW, Color.MAGENTA, Color.RED, Color.PINK, Color.ORANGE};
    int boardX = 200;
    int boardY = 100;
    boolean startup = true;
    @Override
    public void drawPerFrame(Graphics2D g2d)  
    { 
        //Main loop goes here
        if (startup) {
            for(int i = 0; i < board.length; i++) {
                for(int j = 0; j < board[0].length; j++) {
                    Color color = (colors[(int)(Math.random()*5)]);
                    Square square = new Square(j * squareWidth, i * squareWidth, squareWidth, color);
                    board[i][j] = square;
                }
            }
            startup = false;
        }
        fill(0, 0, board[0][0].getColor());
        drawBoard(g2d);
        if (Keys.space) {
            startup = true;
        }
        selection();
    } 
        //Methods go HERE
    public void drawBoard(Graphics2D g2d) 
    {
        for(int i = 0; i < board.length; i++) {
            for(int j = 0; j< board[0].length; j++) {
                board[i][j].draw(g2d);
            }
        }
        board[0][0].setConnected(true);
    }
    public boolean mouseOver(int i, int j) {
        if ((Mouse.x > squareWidth * j && Mouse.x < squareWidth * j + squareWidth) && 
        (Mouse.y > squareWidth * i && Mouse.y < squareWidth * i + squareWidth)) {
            return true;
        }
        else {
            return false;
        }
    }
    public void selection() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (mouseOver(i,j) == true) {
                    if (Mouse.button == true){
                        if (selectable(i,j)) {
                            fill(i,j,board[i][j].getColor());
                        }
                    }
                }
            }
        }
    }
    public boolean selectable(int row, int col) {
        if (board[row][col].getConnected()) {
            return false;
        }
        //left
        if(col!=0) {
            if (board[row][col - 1].getConnected()) {
                return true;
            }
        }
        if(col!=board.length-1) {
            if (board[row][col + 1].getConnected()) {
                return true;
            }
        }
        if(row!=board.length-1) {
            if (board[row + 1][col].getConnected()) {
                return true;
            }
        }
        if(row!=0) {
            if (board[row - 1][col].getConnected()) {
                return true;
            }
        }
        return false;
    }
    public void fill(int i, int j, Color color) {
        if (board[i][j].getConnected() && board[i][j].getColor().equals(color)) {
            return;
        }
        if (!board[i][j].getConnected() && !(board[i][j].getColor().equals(color))) {
            return;
        }
        board[i][j].setConnected(true);
        board[i][j].setColor(color);

        //recall method in 4 directions
        //Moving right
        if(j != board.length-1) {
            fill(i, j+1, color);
        }
        //Moving left
        if(j!=0) {
            fill(i, j-1, color);
        }
        //Moving down
        if(i!=0) {
            fill(i-1, j, color);
        }
        //Moving up
        if(i != board.length-1) {
            fill(i+1 ,j, color);
        }
    }
}

