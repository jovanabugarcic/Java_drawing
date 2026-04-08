package geometry;

import java.awt.Graphics;
import java.awt.Color;

public class Circle extends Shape{
	protected Point center;
	protected int radius;
	private Color innerColor;
	private Color borderColor;

	
	
	
	public Circle()
	{
		
	}
	
	
	public Circle(Point center,int radius)
	{
		this.center=center;
		this.radius=radius;
	}
	
	public Circle(Circle c)
	{
		this(c.getCenter(), c.getRadius());
	}
	
	@Override
	public boolean contains(int x, int y) {
	    int dx = x - center.getX();
	    int dy = y - center.getY();
	    return dx * dx + dy * dy <= radius * radius;
	}

	
	public double area()
	{
		return radius*radius*Math.PI;
	}
	
	
	public double circumference()
	{
		return 2*radius*Math.PI;
	}
	
	
	public void print()
	{
		System.out.println("Centar: x="+this.center.getX()+",y="+this.center.getY()+",radius="+this.radius+",seelcted="+this.selected);
	}
	
	
	@Override
	public String toString()
	{
		return "Centar: x="+this.center.getX()+",y="+this.center.getY()+",radius="+this.radius+",selcted="+this.selected;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (this.getClass() != obj.getClass())
			return false;
		Circle other = (Circle) obj;
		return  radius == other.radius && selected == other.selected;
	}
	
	@Override
	public void moveTo(int x, int y)
	{
		center.moveTo(x, y);
	}
	
	@Override
	public void moveBy(int x, int y)
	{
		center.moveBy(x, y);
	}
	
	public void draw(Graphics g) {
	    // crtamo unutrasnjost
	    g.setColor(innerColor);
	    g.fillOval(center.getX() - radius, center.getY() - radius, 2 * radius, 2 * radius);

	    // crtamo border
	    g.setColor(borderColor);
	    g.drawOval(center.getX() - radius, center.getY() - radius, 2 * radius, 2 * radius);

	    // crtanje selekcije
	    if (isSelected()) {
	        g.setColor(Color.BLUE);
	        g.drawRect(center.getX() - 2, center.getY() - 2, 4, 4);
	        g.drawRect(center.getX() - radius - 2, center.getY() - 2, 4, 4);
	        g.drawRect(center.getX() + radius - 2, center.getY() - 2, 4, 4);
	        g.drawRect(center.getX() - 2, center.getY() - radius - 2, 4, 4);
	        g.drawRect(center.getX() - 2, center.getY() + radius - 2, 4, 4);
	    }
	}

	
	@Override
	public int compareTo(Object o)
	{
		if (o instanceof Circle)
		{
			Circle shapeToCompare=(Circle) o;
			return (int)(this.area()-shapeToCompare.area());
		}
		else
			return 0;
	}
	
	public Point getCenter() {
		return center;
	}
	public void setCenter(Point center) {
		this.center = center;
	}
	public int getRadius() {
		return radius;
	}
	public void setRadius(int radius) throws Exception{
		if(radius<=0) {
			throw new Exception("Radius ne moze biti manji od 0!");
		}
		this.radius=radius;
	}
	public boolean isSelected() {
		return selected;
	}
	public void setSelected(boolean selected) {
		this.selected = selected;
	}


	public Color getInnerColor() {
		return innerColor;
	}


	public void setInnerColor(Color innerColor) {
		this.innerColor = innerColor;
	}


	public Color getBorderColor() {
		return borderColor;
	}


	public void setBorderColor(Color borderColor) {
		this.borderColor = borderColor;
	}
	
	

	
	
	
}
