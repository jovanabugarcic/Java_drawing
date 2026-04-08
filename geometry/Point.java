package geometry;

import java.awt.Graphics;
import java.awt.Color;

public class Point extends Shape {
	private int X;
	private int Y;
	private Color color;
	
	public Point ()
	{
		
	}
	public Point(int X, int Y) {
		
		this.X=X;
		this.Y=Y;
	
	}
	public Point(int xCoord, int yCoord, boolean selected) {
		this(xCoord, yCoord);
		this.selected = selected;
	}
	
	
	public double distance(double x,double y)
	{
		return Math.sqrt(Math.pow(x-X, 2)+Math.pow(y-Y, 2));
	}
	
	@Override
	public String toString()
	{
		return "X: "+this.getX()+" Y: "+this.getY();
	}
	
	@Override
	public boolean equals(Object obj)
	{
		if (this==obj)
			return true;
		if(obj==null)
			return false;
		if(this.getClass()!=obj.getClass())
			return false;
		Point other=(Point) obj;
		return X==other.getX() && Y==other.getY();
	}
	
	public double distance(Point point2) {
		double dx = X - point2.X;
		double dy = this.Y - point2.Y;
		double d = Math.sqrt(dx * dx + dy * dy);
		return d;
	}
	
	public double distance(int xCoord, int yCoord) {
		double dx = this.X - xCoord;
		double dy = this.Y - yCoord;
		double d = Math.sqrt(dx * dx + dy * dy);
		return d;
	}
	
	public boolean contains(int x, int y) {
		if (this.distance(x, y) <= 2)
			return true;
		return false;
	}
	
	public void draw(Graphics g) {
		g.drawLine(X-2, Y, X+2, Y);
		g.drawLine(X, Y-2, X, Y+2);
		if(selected) {
			g.setColor(Color.blue);
			g.drawRect(X-2, Y-2, 4, 4);
			g.setColor(Color.black);
		}
	}
	
	
	@Override
	public void moveTo(int x, int y)
	{
		this.X=x;
		this.Y=y;
	}
	
	@Override
	public void moveBy(int x, int y)
	{
		this.X+=x;
		this.Y+=y;
	}
	
	@Override
	public int compareTo(Object o)
	{
		if (o instanceof Point)
		{
			Point shapeToCompare=(Point)o;
			return (int)this.distance(new Point(0, 0)) - (int)shapeToCompare.distance(new Point (0, 0));
		}
		else
		return 0;
	}
	
	public int getX() {
		return X;
	}
	public int getY() {
		return Y;
	}
	
	
	public void setX(int x) {
		X = x;
	}
	public void setY(int y) {
		Y = y;
	}
	
	public Color getColor() {
		return color;
	}

	public void setColor(Color color) {
		this.color = color;
	}
	
	public static void nesto()
	{
		
	}
	
	
	
	
}
