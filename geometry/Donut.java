package geometry;

import java.awt.Graphics;
import java.awt.Color;

public class Donut extends Circle {
private int innerRadius;
private Color innerColor;
private Color borderColor;
private Color backgroundColor= Color.white; 


public Donut()
{
	super();
}

public Donut(Point center, int radius, int innerRadius)
{
	super(center, radius);
	this.innerRadius=innerRadius;
}


public Donut(Point center, int radius, int innerRadius, boolean selected) 
{
	this(center, radius, innerRadius);
	this.setSelected(selected);
}

@Override
public boolean contains(int x, int y) {
    int dx = x - center.getX();
    int dy = y - center.getY();
    int dist2 = dx * dx + dy * dy;
    return dist2 <= radius * radius && dist2 >= innerRadius * innerRadius;
}


@Override
public double area()
{
	double area = super.area() - innerRadius*innerRadius*Math.PI;
	return area;
}

@Override
public String toString()
{
	return super.toString()+", inner radius: "+ getInnerRadius();
}


@Override
public boolean equals(Object obj) {
	if (obj instanceof Donut)
	{
		Donut pomocna=(Donut) obj;
	if (super.equals(pomocna)&& this.innerRadius==pomocna.innerRadius)
		return true;
	else
	{
		return false;
	}}
	else 
		return false;
}

public void draw(Graphics g) {
    // spoljasnji krug - unutrasnjost
    g.setColor(innerColor);
    g.fillOval(getCenter().getX() - getRadius(), getCenter().getY() - getRadius(), 2 * getRadius(), 2 * getRadius());

    // unutrasnji krug - rupa
    g.setColor(getBackgroundColor()); // boja pozadine panela
    g.fillOval(getCenter().getX() - innerRadius, getCenter().getY() - innerRadius, 2 * innerRadius, 2 * innerRadius);

    // border spoljasnji
    g.setColor(borderColor);
    g.drawOval(getCenter().getX() - getRadius(), getCenter().getY() - getRadius(), 2 * getRadius(), 2 * getRadius());

    // border unutrasnji
    g.drawOval(getCenter().getX() - innerRadius, getCenter().getY() - innerRadius, 2 * innerRadius, 2 * innerRadius);

    // selekcija
    if (isSelected()) {
        g.setColor(Color.BLUE);
        g.drawRect(getCenter().getX() - 2, getCenter().getY() - 2, 4, 4);
        g.drawRect(getCenter().getX() - innerRadius - 2, getCenter().getY() - 2, 4, 4);
        g.drawRect(getCenter().getX() + innerRadius - 2, getCenter().getY() - 2, 4, 4);
        g.drawRect(getCenter().getX() - 2, getCenter().getY() - innerRadius - 2, 4, 4);
        g.drawRect(getCenter().getX() - 2, getCenter().getY() + innerRadius - 2, 4, 4);
    }
}

@Override
public int compareTo(Object o)
{
	if (o instanceof Donut)
	{
		Donut shapeToCompare=(Donut)o;
		return (int)(this.area()-shapeToCompare.area());
	}
	else
		return 0;
}

public int getInnerRadius() {
	return innerRadius;
}
public void setInnerRadius(int innerRadius) {
	this.innerRadius = innerRadius;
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

public Color getBackgroundColor() {
	return backgroundColor;
}

public void setBackgroundColor(Color backgroundColor) {
	this.backgroundColor = backgroundColor;
}



}
