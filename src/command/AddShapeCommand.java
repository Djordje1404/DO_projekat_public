package command;

import geometry.Shape;
import model.DrawingModel;
import util.LogFormatter;

public class AddShapeCommand implements Command {

	private DrawingModel model;
	private Shape shape;
	
	public AddShapeCommand(DrawingModel model, Shape shape) {
		this.model = model;
		this.shape = shape;
	}

	@Override
	public void execute() {
		model.addShape(shape);
	}
	
	@Override
	public void unexecute() {
		model.removeShape(shape);
	}

	@Override
	public String getLogText() {
		return "Added -> " + LogFormatter.formatShape(shape);
	}
	
	

}
