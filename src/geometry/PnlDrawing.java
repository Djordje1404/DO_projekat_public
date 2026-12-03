package geometry;

import javax.swing.JOptionPane;

import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JPanel;

/*import drawing.DlgCircle;
import drawing.DlgDonut;
import drawing.DlgLine;
import drawing.DlgPoint;
import drawing.DlgRect;*/

import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;


/**
 * Legacy class from the original OOIT project.
 * It is kept only as an archive and is not used in the final MVC-based solution.
 */
public class PnlDrawing extends JPanel implements MouseListener {

	int check;
	ArrayList<Shape> shapes = new ArrayList<Shape>();
	Shape selected;
	int x;
	int y;
	int x2;
	int y2;
	Point startPoint;

	/**
	 * Create the panel.
	 */

	/*
	 * public PnlDrawing() { addMouseListener(new MouseAdapter() {
	 * 
	 * @Override public void mouseClicked(MouseEvent e) {
	 * 
	 * } });
	 * 
	 * }
	 */
	public PnlDrawing() {
		setLayout(new BorderLayout(0, 0));
		addMouseListener(this);
	}

	public void check(int c) {
		check = c;
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		x = e.getX();
		y = e.getY();
		if (check == 6)
			this.selection(getGraphics());
		else if (check == 1 || check == 3 || check == 4 || check == 5 || check == 2)
			this.paint(getGraphics());
	}

	public void delete() {
		if (shapes.isEmpty())
			JOptionPane.showMessageDialog(null, "You must to add shape first!");
		else if (selected == null)
			JOptionPane.showMessageDialog(null, "You must to select a shape!");
		else {
			int confirmation = JOptionPane.showConfirmDialog(null, "Are you sure?", "Delete shape",
					JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
			if (confirmation == 0) {
				for (int i = 0; i < shapes.size(); i++) {
					if (shapes.get(i).isSelected()) {
						shapes.remove(shapes.get(i));
						selected = null;
					}
				}
				getGraphics().clearRect(0, 0, this.getWidth(), this.getHeight());
				for (int j = 0; j < shapes.size(); j++)
					shapes.get(j).draw(getGraphics());
			}
		}

	}

	public void modify() {
		if (shapes.isEmpty())
			JOptionPane.showMessageDialog(null, "You need to add shape first!");
		else if (selected == null)
			JOptionPane.showMessageDialog(null, "You need to select a shape!");
		else {
			for (int i = 0; i < shapes.size(); i++) {
				if (shapes.get(i).isSelected() && shapes.get(i) instanceof Circle
						&& (shapes.get(i) instanceof Donut == false)) {
					DlgCircle dlg = new DlgCircle();
					Circle temp = (Circle) shapes.get(i);
					dlg.getTxtXc().setText(String.valueOf(temp.getCenter().getX()));
					dlg.getTxtYc().setText(String.valueOf(temp.getCenter().getY()));
					dlg.getTxtRadiusC().setText(String.valueOf(temp.getRadius()));
					dlg.getBtnColor().setBackground(temp.getColor());
					dlg.getBtnInnerColor().setBackground(temp.getInnerColor());
					dlg.setTitle("Modify circle");
					dlg.setVisible(true);
					if (dlg.isOk()) {
						Circle c = new Circle(
								new Point(Integer.parseInt(dlg.getTxtXc().getText().toString()),
										Integer.parseInt(dlg.getTxtYc().getText().toString())),
								Integer.parseInt(dlg.getTxtRadiusC().getText().toString()), false,
								dlg.getBtnColor().getBackground(), dlg.getBtnInnerColor().getBackground());
						shapes.set(i, c);
						selected = null;
					}
				} else if (shapes.get(i).isSelected() && shapes.get(i) instanceof Donut) {
					DlgDonut dlg = new DlgDonut();
					Donut temp = (Donut) shapes.get(i);
					dlg.getTxtXd().setText(String.valueOf(temp.getCenter().getX()));
					dlg.getTxtYd().setText(String.valueOf(temp.getCenter().getY()));
					dlg.getTxtRadiusD().setText(String.valueOf(temp.getRadius()));
					dlg.getTxtInnerRadiusD().setText(String.valueOf(temp.getInnerRadius()));
					dlg.getBtnColor().setBackground(temp.getColor());
					dlg.getBtnInnerColor().setBackground(temp.getInnerColor());
					dlg.setTitle("Modify donut");
					dlg.setVisible(true);
					if (dlg.isOk()) {
						Donut d = new Donut(
								new Point(Integer.parseInt(dlg.getTxtXd().getText().toString()),
										Integer.parseInt(dlg.getTxtYd().getText().toString())),
								Integer.parseInt(dlg.getTxtRadiusD().getText().toString()),
								Integer.parseInt(dlg.getTxtInnerRadiusD().getText().toString()), false,
								dlg.getBtnColor().getBackground(), dlg.getBtnInnerColor().getBackground());
						shapes.set(i, d);
						selected = null;
					}

				} else if (shapes.get(i).isSelected() && shapes.get(i) instanceof Rectangle) {
					DlgRectangle dlg = new DlgRectangle();
					Rectangle temp = (Rectangle) shapes.get(i);
					dlg.getTxtY().setText(String.valueOf(temp.getUpperLeft().getY()));
					dlg.getTxtX().setText(String.valueOf(temp.getUpperLeft().getX()));
					dlg.getTxtWidth().setText(String.valueOf(temp.getWidth()));
					dlg.getTxtHeight().setText(String.valueOf(temp.getHeight()));
					dlg.getBtnColor().setBackground(temp.getColor());
					dlg.getBtnInnerColor().setBackground(temp.getInnerColor());
					dlg.setTitle("Modify rectangle");
					dlg.setVisible(true);
					if (dlg.isOk()) {
						Rectangle r = new Rectangle(
								new Point(Integer.parseInt(dlg.getTxtX().getText().toString()),
										Integer.parseInt(dlg.getTxtY().getText().toString())),
								Integer.parseInt(dlg.getTxtWidth().getText().toString()),
								Integer.parseInt(dlg.getTxtHeight().getText().toString()), false,
								dlg.getBtnColor().getBackground(), dlg.getBtnInnerColor().getBackground());
						shapes.set(i, r);
						selected = null;
					}
				} else if (shapes.get(i).isSelected() && shapes.get(i) instanceof Point) {
					DlgPoint dlg = new DlgPoint();
					Point temp = (Point) shapes.get(i);
					dlg.getTxtXp().setText(String.valueOf(temp.getX()));
					dlg.getTxtYp().setText(String.valueOf(temp.getY()));
					dlg.getBtnColor().setBackground(temp.getColor());
					dlg.setTitle("Modify point");
					dlg.setVisible(true);
					if (dlg.isOk()) {
						Point p3 = new Point(Integer.parseInt(dlg.getTxtXp().getText().toString()),
								Integer.parseInt(dlg.getTxtYp().getText().toString()), false,
								dlg.getBtnColor().getBackground());
						shapes.set(i, p3);
						selected = null;
					}
				} else if (shapes.get(i).isSelected() && shapes.get(i) instanceof Line) {
					DlgLine dlg = new DlgLine();
					Line temp = (Line) shapes.get(i);
					dlg.getTxtXsp().setText(String.valueOf(temp.getStartPoint().getX()));
					dlg.getTxtXep().setText(String.valueOf(temp.getEndPoint().getX()));
					dlg.getTxtYsp().setText(String.valueOf(temp.getStartPoint().getY()));
					dlg.getTxtYep().setText(String.valueOf(temp.getEndPoint().getY()));
					dlg.getBtnColor().setBackground(temp.getColor());
					dlg.setTitle("Modify line");
					dlg.setVisible(true);
					if (dlg.isOk()) {
						Line l = new Line(
								new Point(Integer.parseInt(dlg.getTxtXsp().getText().toString()),
										Integer.parseInt(dlg.getTxtYsp().getText().toString())),
								new Point(Integer.parseInt(dlg.getTxtXep().getText().toString()),
										Integer.parseInt(dlg.getTxtYep().getText().toString())),
								false, dlg.getBtnColor().getBackground());
						shapes.set(i, l);
						selected = null;
					}
				}
			}
			getGraphics().clearRect(0, 0, this.getWidth(), this.getHeight());
			for (int j = 0; j < shapes.size(); j++)
				shapes.get(j).draw(getGraphics());
		}
	}

	public void selection(Graphics g) {
		for (int i = 0; i < shapes.size(); i++) {
			if (shapes.get(i).contains(x, y)) {
				selected = shapes.get(i);
				getGraphics().clearRect(0, 0, this.getWidth(), this.getHeight());
				for (int j = 0; j < shapes.size(); j++) {
					shapes.get(j).setSelected(false);
					shapes.get(j).draw(getGraphics());
				}
				selected.setSelected(true);
				selected.draw(getGraphics());
			}
		}
	}

	public void paint(Graphics g) {
		if (check == 1) {
			Point p = new Point(x, y);
			p.draw(getGraphics());
			p.setColor(Color.BLACK);
			shapes.add(p);
		} else if (check == 2) {
			if (startPoint == null) {
				startPoint = new Point(x, y);
			} else {
				Point endPoint = new Point(x, y);
				Line l = new Line(startPoint, endPoint);
				l.draw(getGraphics());
				l.setColor(Color.BLACK);
				shapes.add(l);
				startPoint = null;
			}
		} else if (check == 3) {
			DlgRectangle dlgR = new DlgRectangle();
			dlgR.txtX.setText(String.valueOf(x));
			dlgR.txtY.setText(String.valueOf(y));
			dlgR.txtX.setEditable(false);
			dlgR.txtY.setEditable(false);
			dlgR.setVisible(true);

			if (dlgR.isOk) {
				try {
					String width = dlgR.txtWidth.getText().toString();
					int intWidth = Integer.parseInt(width);
					String height = dlgR.txtHeight.getText().toString();
					int intHeight = Integer.parseInt(height);
					Color c = dlgR.getColor();
					Color innerC = dlgR.getInnerColor();
					Rectangle r = new Rectangle(new Point(x, y), intWidth, intHeight, false, c, innerC);
					r.draw(getGraphics());
					shapes.add(r);

				} catch (Exception e) {
					JOptionPane.showMessageDialog(null, "You must to enter numbers!");
				}

			}
		} else if (check == 4) {
			DlgCircle dlgC = new DlgCircle();
			dlgC.txtXc.setText(String.valueOf(x));
			dlgC.txtYc.setText(String.valueOf(y));
			dlgC.txtXc.setEditable(false);
			dlgC.txtYc.setEditable(false);
			dlgC.setVisible(true);

			if (dlgC.isOk) {
				String radius = dlgC.txtRadiusC.getText().toString();
				int intRadius = Integer.parseInt(radius);
				Color c = dlgC.getColor();
				Color innerC = dlgC.getInnerColor();
				Circle circle = new Circle(new Point(x, y), intRadius, false, c, innerC);
				circle.draw(getGraphics());
				shapes.add(circle);
			}
		} else if (check == 5) {
			DlgDonut dlgD = new DlgDonut();
			dlgD.getTxtXd().setText(String.valueOf(x));
			dlgD.getTxtYd().setText(String.valueOf(y));
			dlgD.getTxtXd().setEditable(false);
			dlgD.getTxtYd().setEditable(false);
			dlgD.setVisible(true);

			if (dlgD.isOk) {
				Color c = dlgD.getColor();
				Color innerC = dlgD.getInnerColor();
				Donut d = new Donut(new Point(x, y), Integer.parseInt(dlgD.txtRadiusD.getText().toString()),
						Integer.parseInt(dlgD.txtInnerRadiusD.getText().toString()), false, c, innerC);
				d.draw(getGraphics());
				shapes.add(d);
			}
		}

	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub

	}

}
