package view;

import java.awt.Graphics;
import javax.swing.JPanel;
import model.DrawingModel;
import geometry.Shape;

public class DrawingView extends JPanel{

	private static final long serialVersionUID = 1L;
	private DrawingModel model;

	public DrawingView(DrawingModel model) {
		this.model = model;
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		for (Shape shape : model.getShapes()) {
			shape.draw(g);
		}
	}
	
	
}
