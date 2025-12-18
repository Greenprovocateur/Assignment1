package models;

public class Point {
    private double x;
    private double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void setx(){
        this.x = x;
    }

    public void sety(){
        this.y = y;
    }

    public double getX(){
        return x;
    }

    public double getY(){
        return y;
    }// constructor having both parameters

    public double distance(Point dest){
        return Math.sqrt(Math.pow(this.x - dest.getX(), 2)) + Math.pow(this.y - dest.getY(), 2);
    }// distance(Point dest) - distance from current point to the dest point

   public String toString(){
       return "(" + x + ", " + y + ")";
   } // toString
}
