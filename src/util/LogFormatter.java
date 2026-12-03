package util;

import java.awt.Color;
import java.util.List;
import java.util.stream.Collectors;

import adapter.HexagonAdapter;
import geometry.Circle;
import geometry.Donut;
import geometry.Line;
import geometry.Point;
import geometry.Rectangle;
import geometry.Shape;

public class LogFormatter {

	private LogFormatter() {
		
	}
	
	public static String formatShape(Shape shape) {
		if(shape instanceof Point) {
			Point point = (Point) shape;
			return "Point[x=" + point.getX() + ", y=" + point.getY() + ", outline=" + formatColor(point.getColor()) + "]";
		}
		
		if(shape instanceof Line) {
			Line line = (Line) shape;
			return "Line[start=" + formatPoint(line.getStartPoint()) + ", end=" + formatPoint(line.getEndPoint()) + ", outline=" + formatColor(line.getColor()) + "]";
		}
		
		if(shape instanceof Rectangle) {
			Rectangle rectangle = (Rectangle) shape;
			return "Rectangle[upperLeft=" + formatPoint(rectangle.getUpperLeft())
				+ ", width=" + rectangle.getWidth()
				+ ", height=" + rectangle.getHeight()
				+ ", outline=" + formatColor(rectangle.getColor())
				+ ", inner=" + formatColor(rectangle.getInnerColor()) + "]";
		}
		
		if(shape instanceof Donut) {
			Donut donut = (Donut) shape;
			return "Donut[center=" + formatPoint(donut.getCenter())
				+ ", radius=" + donut.getRadius()
				+ ", innerRadius=" + donut.getInnerRadius()
				+ ", outline=" + formatColor(donut.getColor())
				+ ", inner=" + formatColor(donut.getInnerColor()) + "]";
		}
		
		if(shape instanceof Circle) {
			Circle circle = (Circle) shape;
			return "Circle[center=" + formatPoint(circle.getCenter())
				+ ", radius=" + circle.getRadius()
				+ ", outline=" + formatColor(circle.getColor())
				+ ", inner=" + formatColor(circle.getInnerColor()) + "]";
		}
		
		if(shape instanceof HexagonAdapter) {
			HexagonAdapter hexagon = (HexagonAdapter) shape;
			return "Hexagon[center=" + formatPoint(hexagon.getCenter())
				+ ", radius=" + hexagon.getRadius()
				+ ", outline=" + formatColor(hexagon.getColor())
				+ ", inner=" + formatColor(hexagon.getInnerColor()) + "]";
		}
		
		return shape.toString();
	}
	
	public static String formatShapeList(List<Shape> shapes) {
		return shapes.stream()
				.map(LogFormatter::formatShape)
				.collect(Collectors.joining(" | "));
	}
	
	public static String formatPoint(Point point) {
		return "(" + point.getX() + "," + point.getY() + ")";
	}
	
	public static String formatColor(Color color) {
		if(color == null) {
			return "null";
		}
		
		return "(" + color.getRed() + "," + color.getGreen() + "," + color.getBlue() + ")";
	}
	
	
}
