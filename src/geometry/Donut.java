package geometry;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Ellipse2D.Double;

public class Donut extends Circle {

	private int innerRadius;

	public Donut() {

	}

	public Donut(Point center, int r, int innerR) {
		super(center, r); // poziv konstruktora osnovne klase, prosledjujem mu parametre
							// mora biti prva naredba u konstruktoru izvedene klase
		this.innerRadius = innerR; // inicijalizacija obelezja deklarisanih u klasi Donut
	}

	public Donut(Point center, int r, int innerR, boolean selected) {
		this(center, r, innerR);
		setSelected(selected);
	}

	public Donut(Point center, int r, int innerR, boolean selected, Color color) {
		this(center, r, innerR, selected);
		setColor(color);
	}

	public Donut(Point center, int r, int innerR, boolean selected, Color color, Color innerColor) {
		this(center, r, innerR, selected, color);
		setInnerColor(innerColor);
	}

	@Override
	public double area() {

		return super.area() - innerRadius * innerRadius * Math.PI;
		// Koriscenjem rezervisane reci super pozivamo metodu osnovne klase
		// Da smo napisali samo area() doslo bi do rekurzije
	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof Donut) {
			Donut otherDonut = (Donut) obj;
			if (getCenter().equals(otherDonut.getCenter()) && getRadius() == otherDonut.getRadius()
					&& innerRadius == otherDonut.innerRadius)
				return true;
		}
		return false;
	}

	@Override
	public boolean contains(int x, int y) {
		return super.contains(x, y) && getCenter().distance(x, y) >= innerRadius;
		// return getCenter().distance(x,y) <= radius && getCenter().distance(x, y) >=
		// innerRadius;

	}

	@Override
	public boolean contains(Point p) {
		return contains(p.getX(), p.getY());
	}

	@Override
	public String toString() {
		// Center: (xCenter, yCenter), radius = <radius>, innerRadius = <innerRadius>
		return super.toString() + ", innerRadius = " + innerRadius;

	}

	public int getInnerRadius() {
		return innerRadius;
	}

	public void setInnerRadius(int innerRadius) {
		this.innerRadius = innerRadius;
	}

	public void fill(Graphics g) {
//		g.setColor(Color.BLACK);
//		super.fill(g);
//		g.setColor(new Color(238, 238, 238));
//		g.fillOval(this.getCenter().getX() - this.innerRadius + 1, this.getCenter().getY() - this.innerRadius + 1,
//				this.innerRadius * 2 - 2, this.innerRadius * 2 - 2);
		
		Graphics2D g2d = (Graphics2D) g;
		
		Area outerArea = new Area(new Ellipse2D.Double(
				getCenter().getX() - getRadius(),
				getCenter().getY() - getRadius(),
				getRadius() * 2,
				getRadius() * 2));
		
		Area innerArea = new Area(new Ellipse2D.Double(
				getCenter().getX() - innerRadius,
				getCenter().getY() - innerRadius,
				innerRadius * 2,
				innerRadius * 2));
		
		outerArea.subtract(innerArea);
		
		g2d.setColor(getInnerColor());
		g2d.fill(outerArea);
	}

	@Override
	public void draw(Graphics g) {
//		super.draw(g);
//		g.setColor(getColor());
//		g.drawOval(getCenter().getX() - innerRadius, getCenter().getY() - innerRadius, 2 * innerRadius,
//				2 * innerRadius);
//		this.fill(g);
		
		fill(g);

		g.setColor(getColor());
		g.drawOval(getCenter().getX() - getRadius(), getCenter().getY() - getRadius(),
				getRadius() * 2, getRadius() * 2);

		g.drawOval(getCenter().getX() - innerRadius, getCenter().getY() - innerRadius,
				innerRadius * 2, innerRadius * 2);

		if (isSelected()) {
			g.setColor(Color.BLUE);
			g.drawRect(getCenter().getX() - 3, getCenter().getY() - 3, 6, 6);
			g.drawRect(getCenter().getX() - getRadius() - 3, getCenter().getY() - 3, 6, 6);
			g.drawRect(getCenter().getX() + getRadius() - 3, getCenter().getY() - 3, 6, 6);
			g.drawRect(getCenter().getX() - 3, getCenter().getY() - getRadius() - 3, 6, 6);
			g.drawRect(getCenter().getX() - 3, getCenter().getY() + getRadius() - 3, 6, 6);

			g.drawRect(getCenter().getX() - innerRadius - 3, getCenter().getY() - 3, 6, 6);
			g.drawRect(getCenter().getX() + innerRadius - 3, getCenter().getY() - 3, 6, 6);
			g.drawRect(getCenter().getX() - 3, getCenter().getY() - innerRadius - 3, 6, 6);
			g.drawRect(getCenter().getX() - 3, getCenter().getY() + innerRadius - 3, 6, 6);
		}
		
		
		/*
		 * if(selected) { g.setColor(Color.BLUE); g.drawRect(getCenter().getX() -
		 * innerRadius - 2, getCenter().getY() - 2, 4, 4); g.drawRect(getCenter().getX()
		 * + innerRadius - 2, getCenter().getY() - 2, 4, 4);
		 * g.drawRect(getCenter().getX() - 2, getCenter().getY() - innerRadius - 2, 4,
		 * 4); g.drawRect(getCenter().getX() - 2, getCenter().getY() + innerRadius - 2,
		 * 4, 4);
		 * 
		 * }
		 */
	}

	@Override
	public int compareTo(Object o) {
		if (o instanceof Donut)
			return (int) (this.area() - ((Donut) o).area());
		return 0;
	}
	
	@Override
	public Donut clone() {
		try {
			return new Donut(getCenter().clone(), getRadius(), getInnerRadius(), isSelected(), getColor(), getInnerColor());
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

}
