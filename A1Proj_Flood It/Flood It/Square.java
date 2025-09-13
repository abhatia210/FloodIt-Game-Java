import java.awt.*;
/**
 * Write a description of class Square here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Square
{
    // instance variables - replace the example below with your own
    private int x;
    private int y;
    private int size;
    private Color color;
    private boolean connected;

    /**
     * Constructor for objects of class Square
     */
    public Square(int x_new, int y_new, int size1, Color color1)
    {
        // initialise instance variables
        x = x_new;
        y = y_new;
        size = size1;
        color = color1;
        connected = false;
    }

    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    public void draw(Graphics2D g2d)
    {
        // put your code here
        g2d.setColor(color);
        g2d.fillRect(x, y,size,size);
        if (connected) {
            g2d.setStroke(new BasicStroke(3));
            g2d.setColor(Color.WHITE);
            g2d.drawRect(x, y, size, size);
        }
    }
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public int getSize() {
        return size;
    }
    public Color getColor() {
        return color;
    }
    public void setColor(Color color1) {
        color = color1;
    }
    public boolean getConnected() {
        return connected;
    }
    public void setConnected(boolean connected1) {
        connected = connected1;
    }
}
