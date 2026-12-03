package command;

import java.util.ArrayList;
import java.util.List;

import geometry.Shape;
import model.DrawingModel;
import util.LogFormatter;

public class DeleteShapesCommand implements Command{

	private DrawingModel model;
	private List<Shape> shapesToDelete;
	private List<Integer> indexes;
	
	public DeleteShapesCommand(DrawingModel model, List<Shape> shapesToDelete) {
		this.model = model;
		this.shapesToDelete = new ArrayList<>(shapesToDelete);
		this.indexes = new ArrayList<>();
		
		for (Shape shape : this.shapesToDelete) {
			indexes.add(model.getShapes().indexOf(shape));
		}
	}

	@Override
	public void execute() {
		for (Shape shape : shapesToDelete) {
			model.removeShape(shape);
		}
		
	}

	@Override
	public void unexecute() {
		for (int i = 0; i < shapesToDelete.size(); i++) {
			model.addShapeAt(indexes.get(i), shapesToDelete.get(i));
		}
		
	}

	@Override
	public String getLogText() {
		return "Deleted -> " + LogFormatter.formatShapeList(shapesToDelete);
	}
	
	
}
