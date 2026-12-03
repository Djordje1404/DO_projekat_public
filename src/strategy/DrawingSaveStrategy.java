package strategy;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

import geometry.Shape;

public class DrawingSaveStrategy implements SaveStrategy{

	private List<Shape> shapes;
	
	public DrawingSaveStrategy(List<Shape> shapes) {
		this.shapes = new ArrayList<>(shapes);
	}
	
	@Override
	public void save(File file) throws IOException {
		try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
			out.writeObject(shapes);
		}
		
	}
}
