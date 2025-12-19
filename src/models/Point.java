package models;

public class Point {
    private double x;
    private double y;

    // constructor having both parameters
    public Point (double x, double y){
        setX(x);
        setY(y);
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    // distance(Point dest) - distance from current point to the dest point
    public double distance(Point dest){
        return Math.sqrt(Math.pow(this.x - dest.x, 2) + Math.pow(this.y - dest.y, 2));
    }

    // toString
    @Override
    public String toString() {
        return x + "," + y;
    }
}