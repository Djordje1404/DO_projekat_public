package command;

import geometry.Shape;
import model.DrawingModel;
import util.LogFormatter;

public class BringToFrontCommand implements Command {

	private DrawingModel model;
	private Shape shape;
	private int oldIndex;
	private int newIndex;
	
	public BringToFrontCommand(DrawingModel model, Shape shape) {
		this.model = model;
		this.shape = shape;
		this.oldIndex = model.indexOf(shape);
		this.newIndex = model.getShapes().size() - 1;
	}
	
	@Override
	public void execute() {
		model.moveShapeToIndex(shape, newIndex);
	}

	@Override
	public void unexecute() {
		model.moveShapeToIndex(shape, oldIndex);
	}

	@Override
	public String getLogText() {
		return "Bring To Front -> " + LogFormatter.formatShape(shape);
	}

}
