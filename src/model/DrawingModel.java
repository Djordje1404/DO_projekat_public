package model;

import java.util.ArrayList;
import java.util.List;

import geometry.Shape;
import observer.SelectionObserver;

public class DrawingModel {

	private List<Shape> shapes = new ArrayList<>();
	private java.util.List<SelectionObserver> selectionObservers = new java.util.ArrayList<>();
	
	public List<Shape> getShapes() {
		return shapes;
	}
	
	public void addShape(Shape shape) {
		shapes.add(shape);
	}
	
	public void addShapeAt(int index, Shape shape) {
		shapes.add(index, shape);
	}
	
	public void removeShape(Shape shape) {
		shapes.remove(shape);
	}
	
	public void clearSelection() {
		for (Shape shape : shapes) {
			shape.setSelected(false);
		}
	}
	
	public void clearAll() {
		shapes.clear();
	}
	
	public void setShapes(List<Shape> shapes) {
		this.shapes = new ArrayList<>(shapes);
	}
	
	public void addSelectionObserver(SelectionObserver observer) {
		selectionObservers.add(observer);
	}
	
	public void removeSelectionObserver(SelectionObserver observer) {
		selectionObservers.remove(observer);
	}
	
	public void notifySelectionObservers() {
		int selectedCount = getSelectedShapes().size();
		
		for(SelectionObserver observer : selectionObservers) {
			observer.updateSelectionState(selectedCount);
		}
	}
	
	public Shape getSelectedShape() {
		for (Shape shape : shapes) {
			if(shape.isSelected()) {
				return shape;
			}
		}
		return null;
	}
	
	public List<Shape> getSelectedShapes(){
		List<Shape> selectedShapes = new ArrayList<>();
		
		for(Shape shape : shapes) {
			if(shape.isSelected()) {
				selectedShapes.add(shape);
			}
		}
		
		return selectedShapes;
	}
	
	public Shape findShapeAt(int x, int y) {
		for (int i = shapes.size() - 1; i >= 0; i--) {
			if(shapes.get(i).contains(x, y)) {
				return shapes.get(i);
			}
		}
		return null;
	}
	
	public int indexOf(Shape shape) {
		return shapes.indexOf(shape);
	}
	
	public void moveShapeToIndex(Shape shape, int newIndex) {
		int currentIndex = shapes.indexOf(shape);
		
		if(currentIndex == -1 || currentIndex == newIndex) {
			return;
		}
		
		shapes.remove(currentIndex);
		shapes.add(newIndex, shape);
	}
}
