package command;

import javax.swing.JOptionPane;

import geometry.Circle;
import geometry.Donut;
import geometry.Line;
import geometry.Point;
import geometry.Rectangle;
import geometry.Shape;
import adapter.HexagonAdapter;
import util.LogFormatter;

public class UpdateShapeCommand implements Command {

	private Shape originalShape;
	private Shape oldState;
	private Shape newState;

	public UpdateShapeCommand(Shape originalShape, Shape oldState, Shape newState) {
		this.originalShape = originalShape;
		this.oldState = oldState;
		this.newState = newState;
	}

	@Override
	public void execute() {
		copyShapeState(newState, originalShape); //Zelimo da novo stanje prebacimo u originalni objekat u modelu

	}

	@Override
	public void unexecute() {
		copyShapeState(oldState, originalShape);

	}

	public void copyShapeState(Shape source, Shape destination) {
		if (source instanceof Point && destination instanceof Point) {
			Point src = (Point) source;
			Point dst = (Point) destination;

			dst.setX(src.getX());
			dst.setY(src.getY());
			dst.setColor(src.getColor());
			dst.setSelected(src.isSelected());
		} else if (source instanceof Line && destination instanceof Line) {
			Line src = (Line) source;
			Line dst = (Line) destination;

			dst.getStartPoint().setX(src.getStartPoint().getX());
			dst.getStartPoint().setY(src.getStartPoint().getY());
			dst.getEndPoint().setX(src.getEndPoint().getX());
			dst.getEndPoint().setY(src.getEndPoint().getY());
			dst.setColor(src.getColor());
			dst.setSelected(src.isSelected());
		} else if (source instanceof Rectangle && destination instanceof Rectangle) {
			Rectangle src = (Rectangle) source;
			Rectangle dst = (Rectangle) destination;

			dst.getUpperLeft().setX(src.getUpperLeft().getX());
			dst.getUpperLeft().setY(src.getUpperLeft().getY());
			dst.setWidth(src.getWidth());
			dst.setHeight(src.getHeight());
			dst.setColor(src.getColor());
			dst.setInnerColor(src.getInnerColor());
			dst.setSelected(src.isSelected());
		} else if (source instanceof Donut && destination instanceof Donut) {
			Donut src = (Donut) source;
			Donut dst = (Donut) destination;

			dst.getCenter().setX(src.getCenter().getX());
			dst.getCenter().setY(src.getCenter().getY());
			try {
				dst.setRadius(src.getRadius());
				dst.setInnerRadius(src.getInnerRadius());
			} catch (Exception e) {
				throw new RuntimeException(e);
			}
			dst.setColor(src.getColor());
			dst.setInnerColor(src.getInnerColor());
			dst.setSelected(src.isSelected());
		} else if (source instanceof Circle && destination instanceof Circle) {
			Circle src = (Circle) source;
			Circle dst = (Circle) destination;

			dst.getCenter().setX(src.getCenter().getX());
			dst.getCenter().setY(src.getCenter().getY());
			try {
				dst.setRadius(src.getRadius());
			} catch (Exception ex) {
				JOptionPane.showMessageDialog(null, "You must enter numbers!");
			}
			dst.setColor(src.getColor());
			dst.setInnerColor(src.getInnerColor());
			dst.setSelected(src.isSelected());
		} else if (source instanceof HexagonAdapter && destination instanceof HexagonAdapter) {
			HexagonAdapter src = (HexagonAdapter) source;
			HexagonAdapter dst = (HexagonAdapter) destination;
			
			dst.getCenter().setX(src.getCenter().getX());
			dst.getCenter().setY(src.getCenter().getY());
			
			try {
				dst.setRadius(src.getRadius());
			} catch(Exception ex) {
				throw new RuntimeException(ex);
			}
			
			dst.setColor(src.getColor());
			dst.setInnerColor(src.getInnerColor());
			dst.setSelected(src.isSelected());
		}
	}

	@Override
	public String getLogText() {
		return "Updated -> " + LogFormatter.formatShape(oldState) + " TO " + LogFormatter.formatShape(newState);
	}

}
