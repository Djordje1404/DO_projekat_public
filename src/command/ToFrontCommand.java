package command;

import geometry.Shape;
import model.DrawingModel;
import util.LogFormatter;

public class ToFrontCommand implements Command {

	private DrawingModel model;
	private Shape shape;
	private int oldIndex;
	private int newIndex;
	
	public ToFrontCommand(DrawingModel model, Shape shape) {
		this.model = model;
		this.shape = shape;
		this.oldIndex = model.indexOf(shape);
		this.newIndex = oldIndex + 1;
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
		return "To Front -> " + LogFormatter.formatShape(shape);
	}

}
