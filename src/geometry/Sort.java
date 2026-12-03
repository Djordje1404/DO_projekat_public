package geometry;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.GridBagLayout;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JScrollPane;
import javax.swing.JList;
import javax.swing.JOptionPane;

import java.awt.event.ActionListener;
import java.util.Arrays;
import java.awt.event.ActionEvent;
import java.awt.Color;

/**
 * Legacy class from the original OOIT project.
 * It is kept only as an archive and is not used in the final MVC-based solution.
 */
public class Sort extends JFrame {

	private JPanel contentPane;
	private DefaultListModel<Rectangle> dlm = new DefaultListModel<Rectangle>();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Sort frame = new Sort();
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
	public Sort() {
		setTitle("Radivoj\u0161i\u0107 \u0110or\u0111e IT53-2020");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 139, 139));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);

		JPanel panel = new JPanel();
		panel.setBackground(new Color(0, 139, 139));
		contentPane.add(panel, BorderLayout.CENTER);
		GridBagLayout gbl_panel = new GridBagLayout();
		gbl_panel.columnWidths = new int[] { 0, 0, 0 };
		gbl_panel.rowHeights = new int[] { 0, 0, 0, 0, 0, 0 };
		gbl_panel.columnWeights = new double[] { 0.0, 1.0, Double.MIN_VALUE };
		gbl_panel.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE };
		panel.setLayout(gbl_panel);

		JButton btnAdd = new JButton("Add a rectangle ");
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DlgStack dlg = new DlgStack();
				dlg.setVisible(true);
				try {
					if (dlg.isOk) {
						String x = dlg.txtX.getText().toString();
						int intX = Integer.parseInt(x);
						String y = dlg.txtY.getText().toString();
						int intY = Integer.parseInt(y);
						String width = dlg.txtWidth.getText().toString();
						int intWidth = Integer.parseInt(width);
						String height = dlg.txtHeight.getText().toString();
						int intHeight = Integer.parseInt(height);
						if (intWidth >= 0 && intHeight >= 0) {
							Rectangle r = new Rectangle(new Point(intX, intY), intWidth, intHeight);
							dlm.addElement(r);
						} else
							JOptionPane.showMessageDialog(null, "The area cannot be negative!", "Warning!",
									JOptionPane.ERROR_MESSAGE);
					}
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "You must enter numbers!", "Error!", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		GridBagConstraints gbc_btnAdd = new GridBagConstraints();
		gbc_btnAdd.insets = new Insets(0, 0, 5, 5);
		gbc_btnAdd.gridx = 0;
		gbc_btnAdd.gridy = 2;
		panel.add(btnAdd, gbc_btnAdd);

		JScrollPane scrollPane = new JScrollPane();
		GridBagConstraints gbc_scrollPane = new GridBagConstraints();
		gbc_scrollPane.gridheight = 5;
		gbc_scrollPane.fill = GridBagConstraints.BOTH;
		gbc_scrollPane.gridx = 1;
		gbc_scrollPane.gridy = 0;
		panel.add(scrollPane, gbc_scrollPane);

		JList lstRectangle = new JList();
		lstRectangle.setModel(dlm);
		scrollPane.setViewportView(lstRectangle);

		JButton btnSort = new JButton("Sort rectangles ");
		btnSort.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (!dlm.isEmpty()) {
					Rectangle[] rectangleArray = new Rectangle[dlm.getSize()];
					for (int i = 0; i < rectangleArray.length; i++)
						rectangleArray[i] = dlm.getElementAt(i);
					Arrays.sort(rectangleArray);
					dlm.clear();
					for (int i = 0; i < rectangleArray.length; i++)
						dlm.addElement(rectangleArray[i]);
					JOptionPane.showMessageDialog(null, "Rectangles are sorted by area!", "Sorted!",
							JOptionPane.INFORMATION_MESSAGE);
				} else
					JOptionPane.showMessageDialog(null, "The list is empty!", "Warning!", JOptionPane.ERROR_MESSAGE);
			}

		});
		GridBagConstraints gbc_btnSort = new GridBagConstraints();
		gbc_btnSort.insets = new Insets(0, 0, 5, 5);
		gbc_btnSort.gridx = 0;
		gbc_btnSort.gridy = 3;
		panel.add(btnSort, gbc_btnSort);
	}

}
