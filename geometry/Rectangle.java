package geometry;

import java.awt.Graphics;
import java.awt.Color;

public class Rectangle extends Shape{

		private Point upperLeftPoint;
		private int width;
		private int height;
		private Color innerColor;
		private Color borderColor;
		
		
		public Rectangle()
		{
			
		}
		
		public Rectangle(Point upper,int width,int height)
		{
			upperLeftPoint=upper;
			this.width=width;
			this.height=height;

		}
		public Rectangle(Rectangle rectangle)
		{
			this(rectangle.getUpperLeftPoint(), rectangle.getHeight(), rectangle.getWidth());
		}
		
		@Override
		public boolean contains(int x, int y) {
		    return x >= upperLeftPoint.getX() && x <= upperLeftPoint.getX() + width &&
		           y >= upperLeftPoint.getY() && y <= upperLeftPoint.getY() + height;
		}

		
		public double area()
		{
			return width*height;
		}
		
		public double circumference()
		{
			return 2*height+2*width;
		}
		
		@Override
		public String toString()
		{
			return "Upperleft point: "+ this.upperLeftPoint.getX()+", "+ this.upperLeftPoint.getY()+ " width: "+ this.width+ " hight: "+ this.height;
		}

		public void draw(Graphics g) {
		    // prvo crtamo unutrasnjost
		    g.setColor(innerColor); // pretpostavljam da postoji getter/setter za innerColor
		    g.fillRect(upperLeftPoint.getX(), upperLeftPoint.getY(), width, height);

		    // zatim crtamo border
		    g.setColor(borderColor);
		    g.drawRect(upperLeftPoint.getX(), upperLeftPoint.getY(), width, height);

		    // crtanje selekcije
		    if (isSelected()) {
		        g.setColor(Color.blue);
		        g.drawRect(upperLeftPoint.getX() - 2, upperLeftPoint.getY() - 2, 4, 4);
		        g.drawRect(upperLeftPoint.getX() + width - 2, upperLeftPoint.getY() - 2, 4, 4);
		        g.drawRect(upperLeftPoint.getX() - 2, upperLeftPoint.getY() + height - 2, 4, 4);
		        g.drawRect(upperLeftPoint.getX() + width - 2, upperLeftPoint.getY() + height - 2, 4, 4);
		    }
		}


		
		public boolean equals(Object obj) {
		if(obj instanceof Rectangle) {
			Rectangle pomocni=(Rectangle) obj;
			if(this.upperLeftPoint.equals(pomocni.upperLeftPoint)&& this.height==pomocni.height && this.width==pomocni.width) {
				return true;
			}
			else
				return false;
			}
		else
			return false;
}
		@Override
		public void moveTo(int x, int y)
		{
			upperLeftPoint.moveTo(x, y);
		}
		
		@Override
		public void moveBy(int x, int y)
		{
			upperLeftPoint.moveBy(x, y);
		}
		
		@Override
		public int compareTo(Object o)
		{
			if (o instanceof Rectangle)
			{
				Rectangle shapeToCompare=(Rectangle)o;
				return (int)(this.area()-shapeToCompare.area());
				
			}
			else
				return 0;
		}
		
		
		public Point getUpperLeftPoint() {
			return upperLeftPoint;
		}
		public void setUpperLeftPoint(Point upperLeftPoint) {
			this.upperLeftPoint = upperLeftPoint;
		}
		public int getWidth() {
			return width;
		}
		public void setWidth(int width) {
			this.width = width;
		}
		public int getHeight() {
			return height;
		}
		public void setHeight(int height) {
			this.height = height;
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


