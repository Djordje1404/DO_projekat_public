package controller;

import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.JOptionPane;

import adapter.HexagonAdapter;
import command.AddShapeCommand;
import command.BringToBackCommand;
import command.BringToFrontCommand;
import command.Command;
import command.DeleteShapesCommand;
import command.ToBackCommand;
import command.ToFrontCommand;
import command.UpdateShapeCommand;
import geometry.Circle;
import geometry.DlgCircle;
import geometry.DlgDonut;
import geometry.DlgHexagon;
import geometry.DlgLine;
import geometry.DlgPoint;
import geometry.DlgRectangle;
import geometry.Donut;
import geometry.Line;
import geometry.Point;
import geometry.Rectangle;
import geometry.Shape;
import model.DrawingModel;
import observer.CommandObserver;
import observer.LogObserver;
import strategy.DrawingLoadStrategy;
import strategy.DrawingSaveStrategy;
import strategy.LoadManager;
import strategy.LogLoadStrategy;
import strategy.LogSaveStrategy;
import strategy.SaveManager;
import util.LogFormatter;
import view.DrawingView;

public class DrawingController extends MouseAdapter{

	private DrawingModel model;
	private DrawingView view;
	private int currentTool;
	private Point startPoint;
	
	private Color currentOutlineColor = Color.GRAY;
	private Color currentInnerColor = Color.GRAY;
	
	private Stack<Command> undoStack = new Stack<>();
	private Stack<Command> redoStack = new Stack<>();
	
	private CommandObserver commandObserver;
	private LogObserver logObserver;
	private List<String> logEntries = new ArrayList<>();
	
	private List<String> loadedLogEntries = new ArrayList<>();
	private int loadedLogIndex = 0;
	private boolean logReplayMode = false;
	
	public DrawingController(DrawingModel model, DrawingView view) {
		this.model = model;
		this.view = view;
	}

	public int getCurrentTool() {
		return currentTool;
	}

	public void setCurrentTool(int currentTool) {
		this.currentTool = currentTool;
		
		if(currentTool != 2) {
			startPoint = null;
		}
	}
	
	public Color getCurrentOutlineColor() {
		return currentOutlineColor;
	}

	public void setCurrentOutlineColor(Color currentOutlineColor) {
		if (currentOutlineColor != null) {
			this.currentOutlineColor = currentOutlineColor;
		}
	}

	public Color getCurrentInnerColor() {
		return currentInnerColor;
	}

	public void setCurrentInnerColor(Color currentInnerColor) {
		if (currentInnerColor != null) {
			this.currentInnerColor = currentInnerColor;
		}
	}
	
	public void setCommandObserver(CommandObserver commandObserver) {
		this.commandObserver = commandObserver;
	}
	
	public void setLogObserver(LogObserver logObserver) {
		this.logObserver = logObserver;
		refreshLogView();
	}
	
	public boolean isLogReplayMode() {
		return logReplayMode;
	}
	
	public boolean canReplayNext() {
		return logReplayMode && loadedLogIndex < loadedLogEntries.size();
	}
	
	@Override
	public void mouseClicked(MouseEvent e) {
		int x = e.getX();
		int y = e.getY();
		
		switch(currentTool) {
		case 1:
			addPoint(x,y);
			break;
		case 2:
			addLine(x,y);
			break;
		case 3:
			addRectangle(x,y);
			break;
		case 4:
			addCircle(x,y);
			break;
		case 5:
			addDonut(x,y);
			break;
		case 6:
			addHexagon(x,y);
			break;
		case 7:
			selectShape(x,y);
			break;
		default:
			break;
		}
	}
	
	private void addPoint(int x, int y) {
		Point point = new Point(x, y, false, currentOutlineColor);
		clearSelectionAndLog();
		executeCommand(new AddShapeCommand(model, point));
		
	}
	
	private void addLine(int x, int y) {
		if(startPoint == null) {
			startPoint = new Point(x,y);
		} else {
			Point endPoint = new Point(x,y);
			Line line = new Line(startPoint, endPoint, false, currentOutlineColor);
			
			clearSelectionAndLog();
			executeCommand(new AddShapeCommand(model, line));
			startPoint = null;
		}
		
	}
	
	private void addRectangle(int x, int y) {
		DlgRectangle dlg = new DlgRectangle();
		
		dlg.getTxtX().setText(String.valueOf(x));
		dlg.getTxtY().setText(String.valueOf(y));
		dlg.getTxtX().setEditable(false);
		dlg.getTxtY().setEditable(false);
		
		dlg.getBtnColor().setBackground(currentOutlineColor);
		dlg.getBtnInnerColor().setBackground(currentInnerColor);
		
		dlg.setTitle("Rectangle");
		dlg.setVisible(true);
		
		if(dlg.isOk()) {
			Rectangle rectangle = new Rectangle(
					new Point(x,y),
					Integer.parseInt(dlg.getTxtWidth().getText()),
					Integer.parseInt(dlg.getTxtHeight().getText()),
					false,
					dlg.getBtnColor().getBackground(),
					dlg.getBtnInnerColor().getBackground());
			
			if (!canRectangleFit(
					rectangle.getUpperLeft().getX(),
					rectangle.getUpperLeft().getY(),
					rectangle.getWidth(),
					rectangle.getHeight())) {
				showBoundsError();
				return;
			}
			
			clearSelectionAndLog();
			executeCommand(new AddShapeCommand(model, rectangle));
		}
	}
	
	private void addCircle(int x, int y) {
		DlgCircle dlg = new DlgCircle();
		
		dlg.getTxtXc().setText(String.valueOf(x));
		dlg.getTxtYc().setText(String.valueOf(y));
		dlg.getTxtXc().setEditable(false);
		dlg.getTxtYc().setEditable(false);
		
		dlg.getBtnColor().setBackground(currentOutlineColor);
		dlg.getBtnInnerColor().setBackground(currentInnerColor);
		
		dlg.setTitle("Circle");
		dlg.setVisible(true);
		
		if(dlg.isOk()) {
			Circle circle = new Circle(
					new Point (x, y),
					Integer.parseInt(dlg.getTxtRadiusC().getText()),
					false,
					dlg.getBtnColor().getBackground(),
					dlg.getBtnInnerColor().getBackground());
			
			if (!canCircleFit(
					circle.getCenter().getX(),
					circle.getCenter().getY(),
					circle.getRadius())) {
				showBoundsError();
				return;
			}
			clearSelectionAndLog();
			executeCommand(new AddShapeCommand(model, circle));
		}
	}
	
	private void addDonut(int x, int y) {
		DlgDonut dlg = new DlgDonut();
		
		dlg.getTxtXd().setText(String.valueOf(x));
		dlg.getTxtYd().setText(String.valueOf(y));
		dlg.getTxtXd().setEditable(false);
		dlg.getTxtYd().setEditable(false);
		
		dlg.getBtnColor().setBackground(currentOutlineColor);
		dlg.getBtnInnerColor().setBackground(currentInnerColor);
		
		dlg.setTitle("Donut");
		dlg.setVisible(true);
		
		if(dlg.isOk()) {
			Donut donut = new Donut(
					new Point(x,y),
					Integer.parseInt(dlg.getTxtRadiusD().getText()),
					Integer.parseInt(dlg.getTxtInnerRadiusD().getText()),
					false,
					dlg.getBtnColor().getBackground(),
					dlg.getBtnInnerColor().getBackground());
			
			if (!canCircleFit(
					donut.getCenter().getX(),
					donut.getCenter().getY(),
					donut.getRadius())) {
				showBoundsError();
				return;
			}
			
			clearSelectionAndLog();
			executeCommand(new AddShapeCommand(model, donut));
		}
	}
	
	private void addHexagon(int x, int y) {

		DlgHexagon dlg = new DlgHexagon();

		dlg.getTxtXh().setText(String.valueOf(x));
		dlg.getTxtYh().setText(String.valueOf(y));
		dlg.getTxtXh().setEditable(false);
		dlg.getTxtYh().setEditable(false);

		dlg.getBtnColor().setBackground(currentOutlineColor);
		dlg.getBtnInnerColor().setBackground(currentInnerColor);

		dlg.setTitle("Hexagon");
		dlg.setVisible(true);

		if (dlg.isOk()) {
			HexagonAdapter hexagon = new HexagonAdapter(
					new Point(x, y),
					Integer.parseInt(dlg.getTxtRadiusH().getText()),
					false,
					dlg.getBtnColor().getBackground(),
					dlg.getBtnInnerColor().getBackground());

			if (!canCircleFit(
					hexagon.getCenter().getX(),
					hexagon.getCenter().getY(),
					hexagon.getRadius())) {
				showBoundsError();
				return;
			}

			clearSelectionAndLog();
			executeCommand(new AddShapeCommand(model, hexagon));
		}
	}
	
	private void selectShape(int x, int y) {
		Shape clickedShape = model.findShapeAt(x, y);
		
		if(clickedShape == null) {
			if(!model.getSelectedShapes().isEmpty()) {
				model.clearSelection();
				log("Deselected all.");
			}
		} else {
			boolean newState = !clickedShape.isSelected();
			clickedShape.setSelected(newState);
			
			if(newState) {
				log("Selected -> " + LogFormatter.formatShape(clickedShape));
			} else {
				log("Deselected -> " + LogFormatter.formatShape(clickedShape));
			}
		}
		
		model.notifySelectionObservers();
		view.repaint();
		
	}
	
	public void modifySelected() {
		if(model.getShapes().isEmpty()) {
			JOptionPane.showMessageDialog(null, "You need to add a shape first!");
			return;
		}
		
		if(model.getSelectedShapes().isEmpty()) {
			JOptionPane.showMessageDialog(null, "You need to select a shape!");
			return;
		}
		
		if(model.getSelectedShapes().size() != 1) {
			JOptionPane.showMessageDialog(null, "You must select exactly one shape!");
			return;
		}
		
		Shape selectedShape = model.getSelectedShapes().get(0);
		
		if(selectedShape instanceof Point) {
			modifyPoint((Point) selectedShape);
		} else if(selectedShape instanceof Line) {
			modifyLine((Line) selectedShape);
		} else if(selectedShape instanceof Rectangle) {
			modifyRectangle((Rectangle) selectedShape);
		} else if(selectedShape instanceof Donut) {
			modifyDonut((Donut) selectedShape);
		} else if(selectedShape instanceof Circle) {
			modifyCircle((Circle) selectedShape);
		} else if(selectedShape instanceof HexagonAdapter) {
			modifyHexagon((HexagonAdapter) selectedShape);
		}
		else {
			JOptionPane.showMessageDialog(null, "Modify is not implemented for this type.");
		}
	}
	
	public void deleteSelected() {
		if(model.getShapes().isEmpty()) {
			JOptionPane.showMessageDialog(null, "You must add a shape first!");
			return;
		}
		
		if(model.getSelectedShapes().isEmpty()) {
			JOptionPane.showMessageDialog(null, "You must select a shape!");
			return;
		}
		
		int confirmation = JOptionPane.showConfirmDialog(
				null,
				"Are you sure?",
				"Delete shape",
				JOptionPane.YES_NO_OPTION,
				JOptionPane.QUESTION_MESSAGE);
		
		if(confirmation == JOptionPane.YES_OPTION) {
			ArrayList<Shape> shapesForDelete = new ArrayList<>(model.getSelectedShapes());
			
			executeCommand(new DeleteShapesCommand(model, shapesForDelete));
			
		}
	}
	
	private void modifyPoint(Point point) {
		DlgPoint dlg = new DlgPoint();
		
		dlg.getTxtXp().setText(String.valueOf(point.getX()));
		dlg.getTxtYp().setText(String.valueOf(point.getY()));
		dlg.getBtnColor().setBackground(point.getColor() != null ? point.getColor() : Color.BLACK);
		
		dlg.setTitle("Modify point");
		dlg.setVisible(true);
		
		if(dlg.isOk()) {
			
			Point oldState = point.clone();
			Point newState = point.clone();
			
			newState.setX(Integer.parseInt(dlg.getTxtXp().getText()));
			newState.setY(Integer.parseInt(dlg.getTxtYp().getText()));
			newState.setColor(dlg.getBtnColor().getBackground());
			newState.setSelected(true);
			
			if (!isPointInsideCanvas(newState.getX(), newState.getY())) {
				showBoundsError();
				return;
			}
			executeCommand(new UpdateShapeCommand(point, oldState, newState));
		}
	}
	
	private void modifyLine(Line line) {
		DlgLine dlg = new DlgLine();
		
		dlg.getTxtXsp().setText(String.valueOf(line.getStartPoint().getX()));
		dlg.getTxtYsp().setText(String.valueOf(line.getStartPoint().getY()));
		dlg.getTxtXep().setText(String.valueOf(line.getEndPoint().getX()));
		dlg.getTxtYep().setText(String.valueOf(line.getEndPoint().getY()));
		dlg.getBtnColor().setBackground(line.getColor() != null ? line.getColor() : Color.BLACK);
		
		dlg.setTitle("Modify line");
		dlg.setVisible(true);
		
		if(dlg.isOk()) {
			
			Line oldState = line.clone();
			Line newState = line.clone();
			
			newState.getStartPoint().setX(Integer.parseInt(dlg.getTxtXsp().getText()));
			newState.getStartPoint().setY(Integer.parseInt(dlg.getTxtYsp().getText()));
			newState.getEndPoint().setX(Integer.parseInt(dlg.getTxtXep().getText()));
			newState.getEndPoint().setY(Integer.parseInt(dlg.getTxtYep().getText()));
			newState.setColor(dlg.getBtnColor().getBackground());
			newState.setSelected(true);
			
			if (!canLineFit(
					newState.getStartPoint().getX(),
					newState.getStartPoint().getY(),
					newState.getEndPoint().getX(),
					newState.getEndPoint().getY())) {
				showBoundsError();
				return;
			}
			executeCommand(new UpdateShapeCommand(line, oldState, newState));
		}
	}
	
	private void modifyRectangle(Rectangle rectangle) {
		DlgRectangle dlg = new DlgRectangle();
		
		dlg.getTxtX().setText(String.valueOf(rectangle.getUpperLeft().getX()));
		dlg.getTxtY().setText(String.valueOf(rectangle.getUpperLeft().getY()));
		dlg.getTxtWidth().setText(String.valueOf(rectangle.getWidth()));
		dlg.getTxtHeight().setText(String.valueOf(rectangle.getHeight()));
		dlg.getBtnColor().setBackground(rectangle.getColor() != null ? rectangle.getColor() : Color.BLACK);
		dlg.getBtnInnerColor().setBackground(rectangle.getInnerColor() != null ? rectangle.getInnerColor() : Color.BLACK);
		
		dlg.setTitle("Modify rectangle");
		dlg.setVisible(true);
		
		if(dlg.isOk()) {
			
			Rectangle oldState = rectangle.clone();
			Rectangle newState = rectangle.clone();
			
			newState.getUpperLeft().setX(Integer.parseInt(dlg.getTxtX().getText()));
			newState.getUpperLeft().setY(Integer.parseInt(dlg.getTxtY().getText()));
			newState.setWidth(Integer.parseInt(dlg.getTxtWidth().getText()));
			newState.setHeight(Integer.parseInt(dlg.getTxtHeight().getText()));
			newState.setColor(dlg.getBtnColor().getBackground());
			newState.setInnerColor(dlg.getBtnInnerColor().getBackground());
			newState.setSelected(true);
			
			if (!canRectangleFit(
					newState.getUpperLeft().getX(),
					newState.getUpperLeft().getY(),
					newState.getWidth(),
					newState.getHeight())) {
				showBoundsError();
				return;
			}
			executeCommand(new UpdateShapeCommand(rectangle, oldState, newState));
		}
		
	}
	
	private void modifyCircle(Circle circle) {
		DlgCircle dlg = new DlgCircle();
		
		dlg.getTxtXc().setText(String.valueOf(circle.getCenter().getX()));
		dlg.getTxtYc().setText(String.valueOf(circle.getCenter().getY()));
		dlg.getTxtRadiusC().setText(String.valueOf(circle.getRadius()));
		dlg.getBtnColor().setBackground(circle.getColor() != null ? circle.getColor() : Color.BLACK);
		dlg.getBtnInnerColor().setBackground(circle.getInnerColor() != null ? circle.getInnerColor() : Color.BLACK);
		
		dlg.setTitle("Circle");
		dlg.setVisible(true);
		
		if(dlg.isOk()) {
			try {
			Circle oldState = circle.clone();
			Circle newState = circle.clone();
			
			newState.getCenter().setX(Integer.parseInt(dlg.getTxtXc().getText()));
			newState.getCenter().setY(Integer.parseInt(dlg.getTxtYc().getText()));
			newState.setRadius(Integer.parseInt(dlg.getTxtRadiusC().getText()));
			newState.setColor(dlg.getBtnColor().getBackground());
			newState.setInnerColor(dlg.getBtnInnerColor().getBackground());
			newState.setSelected(true);
			
			if (!canCircleFit(
					newState.getCenter().getX(),
					newState.getCenter().getY(),
					newState.getRadius())) {
				showBoundsError();
				return;
			}
			executeCommand(new UpdateShapeCommand(circle, oldState, newState));
			
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(null, "You must enter numbers!");
			} catch (Exception ex) {
				JOptionPane.showMessageDialog(null, ex.getMessage());
			}
		
		}
		
	}
	
	private void modifyDonut(Donut donut) {
		DlgDonut dlg = new DlgDonut();
		
		dlg.getTxtXd().setText(String.valueOf(donut.getCenter().getX()));
		dlg.getTxtYd().setText(String.valueOf(donut.getCenter().getY()));
		dlg.getTxtRadiusD().setText(String.valueOf(donut.getRadius()));
		dlg.getTxtInnerRadiusD().setText(String.valueOf(donut.getInnerRadius()));
		dlg.getBtnColor().setBackground(donut.getColor() != null ? donut.getColor() : Color.BLACK);
		dlg.getBtnInnerColor().setBackground(donut.getInnerColor() != null ? donut.getInnerColor() : Color.BLACK);
		
		dlg.setTitle("Modify donut");
		dlg.setVisible(true);
		
		if(dlg.isOk()) {
			try {
				Donut oldState = donut.clone();
				Donut newState = donut.clone();
				
				newState.getCenter().setX(Integer.parseInt(dlg.getTxtXd().getText()));
				newState.getCenter().setY(Integer.parseInt(dlg.getTxtYd().getText()));
				newState.setRadius(Integer.parseInt(dlg.getTxtRadiusD().getText()));
				newState.setInnerRadius(Integer.parseInt(dlg.getTxtInnerRadiusD().getText()));
				newState.setColor(dlg.getBtnColor().getBackground());
				newState.setInnerColor(dlg.getBtnInnerColor().getBackground());
				newState.setSelected(true);
				
				if (!canCircleFit(
						newState.getCenter().getX(),
						newState.getCenter().getY(),
						newState.getRadius())) {
					showBoundsError();
					return;
				}
				executeCommand(new UpdateShapeCommand(donut, oldState, newState));
			
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(null, "You must enter numbers!");
			} catch (Exception ex) {
				JOptionPane.showMessageDialog(null, ex.getMessage());
			}
			
		} 
	}
	
	private void modifyHexagon(HexagonAdapter hexagon) {
		DlgHexagon dlg = new DlgHexagon();

		dlg.getTxtXh().setText(String.valueOf(hexagon.getCenter().getX()));
		dlg.getTxtYh().setText(String.valueOf(hexagon.getCenter().getY()));
		dlg.getTxtRadiusH().setText(String.valueOf(hexagon.getRadius()));
		dlg.getBtnColor().setBackground(hexagon.getColor() != null ? hexagon.getColor() : Color.BLACK);
		dlg.getBtnInnerColor().setBackground(hexagon.getInnerColor() != null ? hexagon.getInnerColor() : Color.WHITE);

		dlg.setTitle("Modify hexagon");
		dlg.setVisible(true);

		if (dlg.isOk()) {
			try {
				HexagonAdapter oldState = hexagon.clone();
				HexagonAdapter newState = hexagon.clone();

				newState.getCenter().setX(Integer.parseInt(dlg.getTxtXh().getText()));
				newState.getCenter().setY(Integer.parseInt(dlg.getTxtYh().getText()));
				newState.setRadius(Integer.parseInt(dlg.getTxtRadiusH().getText()));
				newState.setColor(dlg.getBtnColor().getBackground());
				newState.setInnerColor(dlg.getBtnInnerColor().getBackground());
				newState.setSelected(true);

				if (!canCircleFit(
						newState.getCenter().getX(),
						newState.getCenter().getY(),
						newState.getRadius())) {
					showBoundsError();
					return;
				}
				executeCommand(new UpdateShapeCommand(hexagon, oldState, newState));
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(null, "You must enter numbers!");
			} catch (Exception ex) {
				JOptionPane.showMessageDialog(null, ex.getMessage());
			}
		}
	}
	
	private void executeCommand(Command command) {
		command.execute();
		undoStack.push(command);
		redoStack.clear();
		
		log(command.getLogText());
		
		model.notifySelectionObservers();
		notifyCommandObserver();
		view.repaint();
	}
	
	public void undo() {
		if(undoStack.isEmpty()) {
			JOptionPane.showMessageDialog(null, "There is nothing to undo!");
			return;
		}
		
		Command command = undoStack.pop();
		command.unexecute();
		redoStack.push(command);
		
		log("Undo -> " + command.getLogText());
		
		model.notifySelectionObservers();
		notifyCommandObserver();
		view.repaint();
	}
	
	public void redo() {
		if(redoStack.isEmpty()) {
			JOptionPane.showMessageDialog(null, "There is nothing to redo!");
			return;
		}
		
		Command command = redoStack.pop();
		command.execute();
		undoStack.push(command);
		
		log("Redo -> " + command.getLogText());
		
		model.notifySelectionObservers();
		notifyCommandObserver();
		view.repaint();
	}
	
	public boolean canUndo() {
		return !undoStack.isEmpty();
	}
	
	public boolean canRedo() {
		return !redoStack.isEmpty();
	}
	
	public void notifyCommandObserver() {
		if(commandObserver != null) {
			commandObserver.updateCommandStackState(canUndo(), canRedo());
		}
	}
	
	private void log(String text) {
		logEntries.add(text);
		
		if(logObserver != null) {
			logObserver.addLogEntry(text);
		}
	}
	
	private void clearSelectionAndLog() {
		boolean hadSelection = !model.getSelectedShapes().isEmpty();
		
		model.clearSelection();
		
		if(hadSelection) {
			model.notifySelectionObservers();
			view.repaint();
			log("Deselected all.");
		}
	}
	
	public List<String> getLogEntries() {
		return new ArrayList<>(logEntries);
	}
	
	private void refreshLogView() {
		if(logObserver != null) {
			logObserver.setLogEntries(logEntries);
		}
	}
	
	private void clearLogEntries() {
		logEntries.clear();
		if(logObserver != null) {
			logObserver.clearLog();
		}
	}
	
	public void saveLog(File file) throws IOException {
		SaveManager saveManager = new SaveManager();
		saveManager.setSaveStrategy(new LogSaveStrategy(logEntries));
		saveManager.save(file);
	}
	
	public void saveDrawing(File file) throws IOException {
		SaveManager saveManager = new SaveManager();
		saveManager.setSaveStrategy(new DrawingSaveStrategy(model.getShapes()));
		saveManager.save(file);
	}
	
	public void loadLog(File file) throws Exception {
		LoadManager<List<String>> loadManager = new LoadManager<>();
		loadManager.setLoadStrategy(new LogLoadStrategy());
		
		List<String> entriesFromFile = loadManager.load(file);
		
		model.clearAll();
		model.clearSelection();
		
		undoStack.clear();
		redoStack.clear();
		
		startPoint = null;
		currentTool = 0;
		
		clearLogEntries();
		
		loadedLogEntries.clear();
		loadedLogEntries.addAll(entriesFromFile);
		
		loadedLogIndex = 0;
		logReplayMode = true;
		
		model.notifySelectionObservers();
		notifyCommandObserver();
		view.repaint();
	}
	
	public void loadDrawing(File file) throws Exception {
		LoadManager<List<Shape>> loadManager = new LoadManager<>();
		loadManager.setLoadStrategy(new DrawingLoadStrategy());
		
		List<Shape> loadedShapes = loadManager.load(file);
		
		model.setShapes(loadedShapes);
		model.clearSelection();
		
		loadedLogEntries.clear();
		loadedLogIndex = 0;
		logReplayMode = false;
		
		clearLogEntries();
		log("Loaded drawing from file: " + file.getName());
		
		undoStack.clear();
		redoStack.clear();
		
		model.notifySelectionObservers();
		notifyCommandObserver();
		view.repaint();
	}
	
	public void executeNextLoadedLogEntry() {
		if(!canReplayNext()) {
			JOptionPane.showMessageDialog(null, "There are no more log entries to execute.");
			logReplayMode = false;
			return;
		}
		
		String entry = loadedLogEntries.get(loadedLogIndex);
		
		try {
			processLoadedLogEntry(entry);
			loadedLogIndex++;
			
			if(loadedLogIndex >= loadedLogEntries.size()) {
				logReplayMode = false;
			}
			
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(null,
					"Error while processing log entry:\n" + entry + "\n\n" + ex.getMessage(),
					"Replay error",
					JOptionPane.ERROR_MESSAGE);
		}
	}
	
	private void processLoadedLogEntry(String entry) throws Exception {
		if(entry.startsWith("Added -> ")) {
			String shapeText = entry.substring("Added -> ".length());
			Shape shape = parseShape(shapeText);
			executeReplayCommand(new AddShapeCommand(model, shape), entry);
			return;
		}
		
		if(entry.startsWith("Selected -> ")) {
			String shapeText = entry.substring("Selected -> ".length());
			Shape shape = findShapeByLogText(shapeText);
			
			if(shape == null) {
				throw new Exception("Shape for selection was not found.");
			}
			
			shape.setSelected(true);
			log(entry);
			model.notifySelectionObservers();
			view.repaint();
			return;
		}
		
		if(entry.startsWith("Deselected -> ")) {
			String shapeText = entry.substring("Deselected -> ".length());
			Shape shape = findShapeByLogText(shapeText);
			
			if(shape == null) {
				throw new Exception("Shape for deselection was not found.");
			}
			
			shape.setSelected(false);
			log(entry);
			model.notifySelectionObservers();
			view.repaint();
			return;
		}
		
		if(entry.equals("Deselected all.")) {
			model.clearSelection();
			log(entry);
			model.notifySelectionObservers();
			view.repaint();
			return;
		}
		
		if(entry.startsWith("Updated -> ")) {
			String content = entry.substring("Updated -> ".length());
			String[] parts = content.split(" TO ", 2);
			
			if(parts.length != 2) {
				throw new Exception("Invalid update log format.");
			}
			
			String oldShapeText = parts[0];
			String newShapeText = parts[1];
			
			Shape originalShape = findShapeByLogText(oldShapeText);
			
			if(originalShape == null) {
				throw new Exception("Original shape for update was not found.");
			}
			
			Shape oldState = parseShape(oldShapeText);
			Shape newState = parseShape(newShapeText);
			newState.setSelected(true);
			oldState.setSelected(true);
			
			executeReplayCommand(new UpdateShapeCommand(originalShape, oldState, newState), entry);
			return;
			
		}
		
		if(entry.startsWith("Deleted -> ")) {
			String content = entry.substring("Deleted -> ".length());
			String[] parts = content.split("\\s*\\|\\s*");
			
			List<Shape> shapesToDelete = new ArrayList<>();
			
			for(String part : parts) {
				Shape shape = findShapeByLogText(part);
				if(shape == null) {
					throw new Exception("Shape for deletion was not found: " + part);
				}
				shapesToDelete.add(shape);
			}
			
			executeReplayCommand(new DeleteShapesCommand(model, shapesToDelete), entry);
			return;
		}
		
		if(entry.startsWith("To Front -> ")) {
			String shapeText = entry.substring("To Front -> ".length());
			Shape shape = findShapeByLogText(shapeText);
			
			if(shape == null) {
				throw new Exception("Shape for To Front was not found.");
			}
			
			executeReplayCommand(new ToFrontCommand(model, shape), entry);
			return;
		}
		
		if(entry.startsWith("To Back -> ")) {
			String shapeText = entry.substring("To Back -> ".length());
			Shape shape = findShapeByLogText(shapeText);
			
			if(shape == null) {
				throw new Exception("Shape for To Back was not found.");
			}
			
			executeReplayCommand(new ToBackCommand(model, shape), entry);
			return;
		}
		
		if(entry.startsWith("Bring To Front -> ")) {
			String shapeText = entry.substring("Bring To Front -> ".length());
			Shape shape = findShapeByLogText(shapeText);
			
			if(shape == null) {
				throw new Exception("Shape for Bring To Front was not found.");
			}
			
			executeReplayCommand(new BringToFrontCommand(model, shape), entry);
			return;
		}
		
		if(entry.startsWith("Bring To Back -> ")) {
			String shapeText = entry.substring("Bring To Back -> ".length());
			Shape shape = findShapeByLogText(shapeText);
			
			if(shape == null) {
				throw new Exception("Shape for Bring To Back was not found.");
			}
			
			executeReplayCommand(new BringToBackCommand(model, shape), entry);
			return;
		}
		
		if(entry.startsWith("Undo -> ")) {
			undoWithoutLogging();
			log(entry);
			model.notifySelectionObservers();
			notifyCommandObserver();
			view.repaint();
			return;
		}
		
		if(entry.startsWith("Redo -> ")) {
			redoWithoutLogging();
			log(entry);
			model.notifySelectionObservers();
			notifyCommandObserver();
			view.repaint();
			return;
		}
		
		throw new Exception("Unsupported log entry: " + entry);
	}
	
	private void executeReplayCommand(Command command, String originalLogText) {
		command.execute();
		undoStack.push(command);
		redoStack.clear();
		
		log(originalLogText);
		
		model.notifySelectionObservers();
		notifyCommandObserver();
		view.repaint();
	}
	
	private void undoWithoutLogging() {
		if(undoStack.isEmpty()) {
			throw new IllegalStateException("There is nothing to undo.");
		}
		
		Command command = undoStack.pop();
		command.unexecute();
		redoStack.push(command);
	}
	
	private void redoWithoutLogging() {
		if(redoStack.isEmpty()) {
			throw new IllegalStateException("There is nothing to redo.");
		}
		
		Command command = redoStack.pop();
		command.execute();
		undoStack.push(command);
	}
	
	private Shape findShapeByLogText(String shapeText) {
		for(Shape shape : model.getShapes()) {
			if(LogFormatter.formatShape(shape).equals(shapeText)) {
				return shape;
			}
		}
		return null;
	}
	
	private Shape parseShape(String text) throws Exception {
		if(text.startsWith("Point[")) {
			return parsePoint(text);
		}
		if(text.startsWith("Line[")) {
			return parseLine(text);
		}
		if(text.startsWith("Rectangle[")) {
			return parseRectangle(text);
		}
		if(text.startsWith("Donut[")) {
			return parseDonut(text);
		}
		if(text.startsWith("Circle[")) {
			return parseCircle(text);
		}
		if(text.startsWith("Hexagon[")) {
			return parseHexagon(text);
		}
		
		throw new Exception("Unknown shape format: " + text);
	}
	
	private Point parsePoint(String text) throws Exception {
		Pattern pattern = Pattern.compile(
				"Point\\[x=(-?\\d+), y=(-?\\d+), outline=\\((\\d+),(\\d+),(\\d+)\\)\\]");
		Matcher matcher = pattern.matcher(text);
		
		if(!matcher.matches()) {
			throw new Exception("Invalid point format: " + text);
		}
		
		int x = Integer.parseInt(matcher.group(1));
		int y = Integer.parseInt(matcher.group(2));
		Color outline = new Color(
				Integer.parseInt(matcher.group(3)),
				Integer.parseInt(matcher.group(4)),
				Integer.parseInt(matcher.group(5)));
		
		return new Point(x, y, false, outline);
	}
	
	private Line parseLine(String text) throws Exception {
		Pattern pattern = Pattern.compile(
				"Line\\[start=\\((-?\\d+),(-?\\d+)\\), end=\\((-?\\d+),(-?\\d+)\\), outline=\\((\\d+),(\\d+),(\\d+)\\)\\]");
		Matcher matcher = pattern.matcher(text);
		
		if(!matcher.matches()) {
			throw new Exception("Invalid line format: " + text);
		}
		
		Point start = new Point(
				Integer.parseInt(matcher.group(1)),
				Integer.parseInt(matcher.group(2)));
		
		Point end = new Point(
				Integer.parseInt(matcher.group(3)),
				Integer.parseInt(matcher.group(4)));
		
		Color outline = new Color(
				Integer.parseInt(matcher.group(5)),
				Integer.parseInt(matcher.group(6)),
				Integer.parseInt(matcher.group(7)));
		
		return new Line(start, end, false, outline);
				
	}
	
	private Rectangle parseRectangle(String text) throws Exception {
		Pattern pattern = Pattern.compile(
				"Rectangle\\[upperLeft=\\((-?\\d+),(-?\\d+)\\), width=(\\d+), height=(\\d+), outline=\\((\\d+),(\\d+),(\\d+)\\), inner=\\((\\d+),(\\d+),(\\d+)\\)\\]");
		Matcher matcher = pattern.matcher(text);
		
		if(!matcher.matches()) {
			throw new Exception("Invalid rectangle format: " + text);
		}
		
		Point upperLeft = new Point(
				Integer.parseInt(matcher.group(1)),
				Integer.parseInt(matcher.group(2)));
		
		int width = Integer.parseInt(matcher.group(3));
		int height = Integer.parseInt(matcher.group(4));
		
		Color outline = new Color(
				Integer.parseInt(matcher.group(5)),
				Integer.parseInt(matcher.group(6)),
				Integer.parseInt(matcher.group(7)));
		
		Color inner = new Color(
				Integer.parseInt(matcher.group(8)),
				Integer.parseInt(matcher.group(9)),
				Integer.parseInt(matcher.group(10)));
		
		return new Rectangle(upperLeft, width, height, false, outline, inner);
	}
	
	private Circle parseCircle(String text) throws Exception {
		Pattern pattern = Pattern.compile(
				"Circle\\[center=\\((-?\\d+),(-?\\d+)\\), radius=(\\d+), outline=\\((\\d+),(\\d+),(\\d+)\\), inner=\\((\\d+),(\\d+),(\\d+)\\)\\]");
		Matcher matcher = pattern.matcher(text);

		if (!matcher.matches()) {
			throw new Exception("Invalid circle format: " + text);
		}
		
		Point center = new Point(
				Integer.parseInt(matcher.group(1)),
				Integer.parseInt(matcher.group(2)));
		
		int radius = Integer.parseInt(matcher.group(3));
		
		Color outline = new Color(
				Integer.parseInt(matcher.group(4)),
				Integer.parseInt(matcher.group(5)),
				Integer.parseInt(matcher.group(6)));
		
		Color inner = new Color(
				Integer.parseInt(matcher.group(7)),
				Integer.parseInt(matcher.group(8)),
				Integer.parseInt(matcher.group(9)));
				
		return new Circle(center, radius, false, outline, inner);
	}
	
	private Donut parseDonut(String text) throws Exception {
		Pattern pattern = Pattern.compile(
				"Donut\\[center=\\((-?\\d+),(-?\\d+)\\), radius=(\\d+), innerRadius=(\\d+), outline=\\((\\d+),(\\d+),(\\d+)\\), inner=\\((\\d+),(\\d+),(\\d+)\\)\\]");
		Matcher matcher = pattern.matcher(text);

		if (!matcher.matches()) {
			throw new Exception("Invalid donut format: " + text);
		}

		Point center = new Point(
				Integer.parseInt(matcher.group(1)),
				Integer.parseInt(matcher.group(2)));

		int radius = Integer.parseInt(matcher.group(3));
		int innerRadius = Integer.parseInt(matcher.group(4));

		Color outline = new Color(
				Integer.parseInt(matcher.group(5)),
				Integer.parseInt(matcher.group(6)),
				Integer.parseInt(matcher.group(7)));

		Color inner = new Color(
				Integer.parseInt(matcher.group(8)),
				Integer.parseInt(matcher.group(9)),
				Integer.parseInt(matcher.group(10)));

		return new Donut(center, radius, innerRadius, false, outline, inner);
	}
	
	private HexagonAdapter parseHexagon(String text) throws Exception {
		Pattern pattern = Pattern.compile(
				"Hexagon\\[center=\\((-?\\d+),(-?\\d+)\\), radius=(\\d+), outline=\\((\\d+),(\\d+),(\\d+)\\), inner=\\((\\d+),(\\d+),(\\d+)\\)\\]");
		Matcher matcher = pattern.matcher(text);

		if (!matcher.matches()) {
			throw new Exception("Invalid hexagon format: " + text);
		}

		Point center = new Point(
				Integer.parseInt(matcher.group(1)),
				Integer.parseInt(matcher.group(2)));

		int radius = Integer.parseInt(matcher.group(3));

		Color outline = new Color(
				Integer.parseInt(matcher.group(4)),
				Integer.parseInt(matcher.group(5)),
				Integer.parseInt(matcher.group(6)));

		Color inner = new Color(
				Integer.parseInt(matcher.group(7)),
				Integer.parseInt(matcher.group(8)),
				Integer.parseInt(matcher.group(9)));

		return new HexagonAdapter(center, radius, false, outline, inner);
	}

	private Shape getSingleSelectedShape() {
		if(model.getSelectedShapes().size() != 1) {
			return null;
		}
		
		return model.getSelectedShapes().get(0);
	}
	
	public boolean canToFront() {
		Shape selectedShape = getSingleSelectedShape();
		
		if(selectedShape == null) {
			return false;
		}
		
		return model.indexOf(selectedShape) < model.getShapes().size() - 1;
	}
	
	public boolean canToBack() {
		Shape selectedShape = getSingleSelectedShape();
		
		if(selectedShape == null) {
			return false;
		}
		
		return model.indexOf(selectedShape) > 0;
	}
	
	public boolean canBringToFront() {
		return canToFront();
	}
	
	public boolean canBringToBack() {
		return canToBack();
	}
	
	public void toFront() {
		Shape selectedShape = getSingleSelectedShape();
		
		if(selectedShape == null || !canToFront()) {
			JOptionPane.showMessageDialog(null, "To Front is not available.");
			return;
		}
		
		executeCommand(new ToFrontCommand(model, selectedShape));
	}
	
	public void toBack() {
		Shape selectedShape = getSingleSelectedShape();
		
		if(selectedShape == null || !canToBack()) {
			JOptionPane.showMessageDialog(null, "To Back is not available.");
			return;
		}
		
		executeCommand(new ToBackCommand(model, selectedShape));
	}
	
	public void bringToFront() {
		Shape selectedShape = getSingleSelectedShape();
		
		if(selectedShape == null || !canBringToFront()) {
			JOptionPane.showMessageDialog(null, "Bring To Front is not available.");
			return;
		}
		
		executeCommand(new BringToFrontCommand(model, selectedShape));
	}
	
	public void bringToBack() {
		Shape selectedShape = getSingleSelectedShape();
		
		if(selectedShape == null || !canBringToBack()) {
			JOptionPane.showMessageDialog(null, "Bring To Back is not available.");
			return;
		}
		
		executeCommand(new BringToBackCommand(model, selectedShape));
	}
	
//	==================================================================================
//	Validation helper methods for checking whether shapes fit inside the drawing area.
	
	private int getCanvasWidth() {
		return view.getWidth();
	}

	private int getCanvasHeight() {
		return view.getHeight();
	}

	private boolean isPointInsideCanvas(int x, int y) {
		return x >= 0 && y >= 0 && x < getCanvasWidth() && y < getCanvasHeight();
	}

	private boolean canRectangleFit(int x, int y, int width, int height) {
		return x >= 0
				&& y >= 0
				&& width > 0
				&& height > 0
				&& x + width < getCanvasWidth()
				&& y + height < getCanvasHeight();
	}

	private boolean canCircleFit(int centerX, int centerY, int radius) {
		return radius > 0
				&& centerX - radius >= 0
				&& centerY - radius >= 0
				&& centerX + radius < getCanvasWidth()
				&& centerY + radius < getCanvasHeight();
	}

	private boolean canLineFit(int x1, int y1, int x2, int y2) {
		return isPointInsideCanvas(x1, y1) && isPointInsideCanvas(x2, y2);
	}

	private void showBoundsError() {
		JOptionPane.showMessageDialog(
				null,
				"The shape must fit completely inside the drawing area.");
	}

//	==================================================================================
	
	
}
