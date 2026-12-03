package adapter;

import java.awt.Color;
import java.awt.Graphics;

import geometry.Point;
import geometry.SurfaceShape;
import hexagon.Hexagon;

public class HexagonAdapter extends SurfaceShape {

	private static final long serialVersionUID = 1L;
	
	private Point center;
	private int radius;
	
	private transient Hexagon hexagon;
	
	public HexagonAdapter() {
		this.center = new Point(0,0);
		this.radius = 0;
	}
	
	public HexagonAdapter(Point center, int radius) {
		this.center = center;
		this.radius = radius;
	}
	
	public HexagonAdapter(Point center, int radius, boolean selected) {
		this(center, radius);
		setSelected(selected);
	}
	
	public HexagonAdapter(Point center, int radius, boolean selected, Color outlineColor) {
		this(center, radius, selected);
		setColor(outlineColor);
	}
	
	public HexagonAdapter(Point center, int radius, boolean selected, Color outlineColor, Color innerColor) {
		this(center, radius, selected, outlineColor);
		setInnerColor(innerColor);
	}
	
	public HexagonAdapter(Hexagon hexagon) {
		this(
				new Point(hexagon.getX(), hexagon.getY()),
				hexagon.getR(),
				hexagon.isSelected(),
				hexagon.getBorderColor(),
				hexagon.getAreaColor()
		);
		this.hexagon = hexagon;
	}
	
	private void syncToHexagon() {
		if(hexagon == null) {
			hexagon = new Hexagon(center.getX(), center.getY(), radius);
		} else {
			hexagon.setX(center.getX());
			hexagon.setY(center.getY());
			hexagon.setR(radius);
		}
		
		hexagon.setBorderColor(getColor() != null ? getColor() : Color.BLACK); 
		hexagon.setAreaColor(getInnerColor() != null ? getInnerColor() : Color.WHITE);
		hexagon.setSelected(isSelected());
	}
	
	public Hexagon getHexagon() {
		syncToHexagon();
		return hexagon;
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
	
	public void setRadius(int radius) throws Exception {
		if (radius < 0) {
			throw new Exception("Radius cannot be less than 0.");
		}
		this.radius = radius;
	}
	
	public double area() {
		return 3 * Math.sqrt(3) * radius * radius / 2;
	}

	@Override
	public void moveTo(int x, int y) {
		center.moveTo(x, y);
	}

	@Override
	public void moveBy(int byX, int byY) {
		center.moveBy(byX, byY);
	}

	@Override
	public int compareTo(Object o) {
		if (o instanceof HexagonAdapter) {
			return (int) (this.area() - ((HexagonAdapter) o).area());
		}
		return 0;
	}

	@Override
	public boolean contains(Point p) {
		return contains(p.getX(), p.getY());
	}

	@Override
	public void fill(Graphics s) {
		// Nije potrebna implementacija, jer Hexagon vec sam crta i popunjava svoju unutrasnjost
	}

	@Override
	public boolean contains(int x, int y) {
		syncToHexagon();
		return hexagon.doesContain(x, y);
	}

	@Override
	public void draw(Graphics g) {
		syncToHexagon();
		hexagon.paint(g);
	}
	
	@Override
	public boolean equals(Object obj) {
		if(obj instanceof HexagonAdapter) {
			HexagonAdapter other = (HexagonAdapter) obj;
			return center.equals(other.getCenter()) && radius == other.getRadius();
		}
		return false;
	}
	
	@Override
	public String toString() {
		return "Center: " + center + ", radius: " + radius;
	}
	
	@Override
	public HexagonAdapter clone() {
		return new HexagonAdapter(
				getCenter().clone(),
				getRadius(),
				isSelected(),
				getColor(),
				getInnerColor());
	}

}
