package strategy;

import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.List;

import geometry.Shape;

public class DrawingLoadStrategy implements LoadStrategy<List<Shape>>{

	@SuppressWarnings("unchecked")
	@Override
	public List<Shape> load(File file) throws Exception {
		try(ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))){
			return (List<Shape>) in.readObject();
		}
	}

	
}
