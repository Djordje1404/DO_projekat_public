package command;

import geometry.Shape;
import model.DrawingModel;
import util.LogFormatter;

public class BringToBackCommand implements Command {

	private DrawingModel model;
	private Shape shape;
	private int oldIndex;
	private int newIndex;
	
	
	public BringToBackCommand(DrawingModel model, Shape shape) {
		this.model = model;
		this.shape = shape;
		this.oldIndex = model.indexOf(shape);
		this.newIndex = 0;
		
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
		return "Bring To Back -> " + LogFormatter.formatShape(shape);
	}

}
