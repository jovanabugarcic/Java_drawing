package geometry;

import java.awt.Graphics;
import java.awt.Color;

public class Line extends Shape {
	private Point startPoint;
	private Point endPoint;
	private Color color;
	
	public Line()
	{
		
	}
	public Line(Point start, Point end)
	{
		startPoint=start;
		endPoint=end;
	}
	public Line(Line l)
	{
		this(l.getStartPoint(), l.getEndPoint());
	}
	public double length()
	{
		double d = startPoint.distance(endPoint.getX(), endPoint.getY());
		return d;
	}
	
	public boolean contains(int x, int y)
	{
		Point sadrziTacku = new Point(x, y);
		if(this.startPoint.distance(sadrziTacku) + 
				this.endPoint.distance(sadrziTacku) - length() <= 2)
			return true;
		else
		{
			return false;
		}
	}
	
	public void draw(Graphics g) {
		g.drawLine(startPoint.getX(), startPoint.getY(),
				endPoint.getX(), endPoint.getY());
		if(isSelected()) {
			g.setColor(Color.BLUE);
			g.drawRect(startPoint.getX()-2, startPoint.getY()-2, 4, 4);
			g.drawRect(endPoint.getX()-2, endPoint.getY()-2, 4, 4);
			g.setColor(Color.black);}
		
	}
	public boolean equals(Object obj)
	{
		if(obj instanceof Line)
		{
			Line pomocna=(Line) obj;
			if (this.startPoint.equals(pomocna.startPoint)
					&& this.endPoint.equals(pomocna.endPoint)
					&& this.selected == pomocna.selected)
				return true;
			else
				return false;
		}
		else
			return false;
	}
	
	@Override
	public void moveTo(int x, int y)
	{
		
	}
	
	@Override
	public void moveBy(int x, int y) {
		startPoint.moveBy(x, y);
		endPoint.moveBy(x, y);
		
	}
	
	@Override
	public int compareTo(Object o)
	{
		if(o instanceof Line)
		{
			Line shapeToCompare=(Line)o;
			return (int)(this.length()-shapeToCompare.length());
			
			
		}
		else
			return 0;
	}

	public Point getStartPoint() {
		return startPoint;
	}


	public void setStartPoint(Point startPoint) {
		this.startPoint = startPoint;
	}


	public Point getEndPoint() {
		return endPoint;
	}


	public void setEndPoint(Point endPoint) {
		this.endPoint = endPoint;
	}


	public boolean isSelected() {
		return selected;
	}


	public void setSelected(boolean selected) {
		this.selected = selected;
	}
	public void setColor(Color color) {
		this.color = color;
	}
	
	
	public Color getColor() {
		return color;
	}
	@Override
	public String toString()
	{
		return "Start: "+startPoint+" End: "+this.endPoint.getX()+" "+this.endPoint.getY();
	}
}
