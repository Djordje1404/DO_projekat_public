package geometry;

import java.awt.Color;
import java.awt.Graphics;

public class Point extends Shape {

	private int x;
	private int y;

	public Point() {

	}

	public Point(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public Point(int x, int y, boolean selected) {
		this(x, y);
		this.selected = selected;
	}

	public Point(int x, int y, boolean selected, Color color) {
		this(x, y, selected);
		this.setColor(color);
	}

	public double distance(int x2, int y2) {
		double dx = this.x - x2;
		double dy = this.y - y2;
		double d = Math.sqrt(dx * dx + dy * dy);

		return d;
	}

	public boolean equals(Object obj) {
		if (obj instanceof Point) {
			Point otherPoint = (Point) obj;
			// Smatramo da su 2 tacke jednake ukoliko su im koordinate jednake
			if (this.x == otherPoint.getX() && this.y == otherPoint.getY())
				return true;
			else
				return false;
		} else {
			return false;
		}
	}

	public boolean contains(int x, int y) {
		return this.distance(x, y) <= 2;
	}

	// set i get
	public void setX(int x) {
		this.x = x;
	}

	public int getX() {
		return this.x;
		// moze i return x;
	}

	public void setY(int y) {
		this.y = y;
	}

	public int getY() {
		return this.y;
		// moze i return y;
	}

	public String toString() {
		return "(" + x + "," + y + ")"; // (x,y)
	}

	@Override
	public void draw(Graphics g) {

		g.setColor(getColor() != null ? getColor() : Color.BLACK);
		g.drawLine(x - 2, y, x + 2, y);
		g.drawLine(x, y + 2, x, y - 2);

		if (selected) {
			g.setColor(Color.BLUE);
			g.drawRect(x - 2, y - 2, 4, 4);
		}

	}

	@Override
	public void moveTo(int x, int y) {
		this.x = x;
		this.y = y;

	}

	@Override
	public void moveBy(int byX, int byY) {
		this.x = this.x + byX;
		y += byY; // y = y + byY;
	}

	@Override
	public int compareTo(Object o) {
		if (o instanceof Point)
			return (int) (this.distance(0, 0) - ((Point) o).distance(0, 0));
		return 0;
	}
	
	@Override
	public Point clone() {
		return new Point(getX(), getY(), isSelected(), getColor());
	}
}
