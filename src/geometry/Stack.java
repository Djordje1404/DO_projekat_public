package geometry;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JScrollPane;
import javax.swing.JList;
import javax.swing.JOptionPane;

import java.awt.event.ActionListener;
import java.util.ArrayDeque;
import java.util.Deque;
import java.awt.event.ActionEvent;
import java.awt.Color;

/**
 * Legacy class from the original OOIT project.
 * It is kept only as an archive and is not used in the final MVC-based solution.
 */
public class Stack extends JFrame {

	private JPanel contentPane;
	private Deque<String> stack = new ArrayDeque<String>();
	private DefaultListModel<Rectangle> dlm = new DefaultListModel<Rectangle>();
	JList lstRectangle = new JList();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Stack frame = new Stack();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Stack() {
		setTitle("Radivoj\u0161i\u0107 \u0110or\u0111e IT53-2020");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(102, 205, 170));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);

		JPanel pnlWest = new JPanel();
		pnlWest.setBackground(new Color(135, 206, 235));
		contentPane.add(pnlWest, BorderLayout.WEST);
		GridBagLayout gbl_pnlWest = new GridBagLayout();
		gbl_pnlWest.columnWidths = new int[] { 85, 0 };
		gbl_pnlWest.rowHeights = new int[] { 21, 0, 0, 0, 0, 0, 0, 0, 0 };
		gbl_pnlWest.columnWeights = new double[] { 0.0, Double.MIN_VALUE };
		gbl_pnlWest.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE };
		pnlWest.setLayout(gbl_pnlWest);

		JPanel pnlCenter = new JPanel();
		contentPane.add(pnlCenter, BorderLayout.CENTER);
		GridBagLayout gbl_pnlCenter = new GridBagLayout();
		gbl_pnlCenter.columnWidths = new int[] { 0, 0 };
		gbl_pnlCenter.rowHeights = new int[] { 0, 0, 0, 0 };
		gbl_pnlCenter.columnWeights = new double[] { 1.0, Double.MIN_VALUE };
		gbl_pnlCenter.rowWeights = new double[] { 0.0, 0.0, 1.0, Double.MIN_VALUE };
		pnlCenter.setLayout(gbl_pnlCenter);

		JScrollPane scrollPane = new JScrollPane();
		GridBagConstraints gbc_scrollPane = new GridBagConstraints();
		gbc_scrollPane.gridheight = 3;
		gbc_scrollPane.fill = GridBagConstraints.BOTH;
		gbc_scrollPane.gridx = 0;
		gbc_scrollPane.gridy = 0;
		pnlCenter.add(scrollPane, gbc_scrollPane);

		lstRectangle.setModel(dlm);
		scrollPane.setViewportView(lstRectangle);

		JButton btnAdd = new JButton("Add rectangle");
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DlgStack dlgRectangle = new DlgStack();
				dlgRectangle.setTitle("Adding a rectangle");
				dlgRectangle.setVisible(true);

				try {
					if (dlgRectangle.isOk) {
						String x = dlgRectangle.txtX.getText().toString();
						int intX = Integer.parseInt(x);
						String y = dlgRectangle.txtY.getText().toString();
						int intY = Integer.parseInt(y);
						String width = dlgRectangle.txtWidth.getText().toString();
						int intWidth = Integer.parseInt(width);
						String height = dlgRectangle.txtHeight.getText().toString();
						int intHeight = Integer.parseInt(height);

						if (intWidth > 0 && intHeight > 0) {
							Rectangle r = new Rectangle(new Point(intX, intY), intWidth, intHeight);
							dlm.add(0, r);

							String rectangle = new String();
							rectangle = "Upper left point: (" + dlgRectangle.txtX.getText() + ","
									+ dlgRectangle.txtY.getText() + ") " + "width: " + dlgRectangle.txtWidth.getText()
									+ " " + "height: " + dlgRectangle.txtHeight.getText();
							stack.addFirst(rectangle);
							System.out.println(stack);
						} else {
							JOptionPane.showMessageDialog(null, "Width and height must be positive!", "Warning!",
									JOptionPane.ERROR_MESSAGE);
						}
					}
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "You must enter numbers!", "Error!", JOptionPane.ERROR_MESSAGE);
				}

			}
		});
		GridBagConstraints gbc_btnAdd = new GridBagConstraints();
		gbc_btnAdd.insets = new Insets(0, 0, 5, 0);
		gbc_btnAdd.gridx = 0;
		gbc_btnAdd.gridy = 3;
		pnlWest.add(btnAdd, gbc_btnAdd);

		JButton btnDelete = new JButton("Delete rectangle");
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int index = lstRectangle.getFirstVisibleIndex();
				try {
					DlgStack dlg = new DlgStack();
					dlg.setTitle("Delete rectangle");
					int i = lstRectangle.getFirstVisibleIndex();
					dlg.txtX.setText(String.valueOf(dlm.elementAt(i).getUpperLeft().getX()));
					dlg.txtY.setText(String.valueOf(dlm.elementAt(i).getUpperLeft().getY()));
					dlg.txtWidth.setText(String.valueOf(dlm.elementAt(i).getWidth()));
					dlg.txtHeight.setText(String.valueOf(dlm.elementAt(i).getHeight()));
					dlg.txtX.setEditable(false);
					dlg.txtY.setEditable(false);
					dlg.txtWidth.setEditable((false));
					dlg.txtHeight.setEditable(false);
					dlg.setVisible(true);
					if (dlg.isOk) {
						int option = JOptionPane.showConfirmDialog(null, "Are you sure?", "Rectangle delete",
								JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
						if (option == 0) {
							dlm.remove(index);
							stack.pop();
							System.out.println(stack);
						}
					}

				} catch (Exception e2) {
					JOptionPane.showMessageDialog(null, "The list is empty!");
				}
			}

		});
		GridBagConstraints gbc_btnDelete = new GridBagConstraints();
		gbc_btnDelete.insets = new Insets(0, 0, 5, 0);
		gbc_btnDelete.gridx = 0;
		gbc_btnDelete.gridy = 5;
		pnlWest.add(btnDelete, gbc_btnDelete);

	}

}
