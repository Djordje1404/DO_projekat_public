package geometry;

import java.awt.BorderLayout;

import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Insets;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class DlgCircle extends JDialog {

	private final JPanel contentPanel = new JPanel();

	protected JTextField txtXc;
	protected JTextField txtYc;
	protected JTextField txtRadiusC;
	protected boolean isOk;
	protected Color color;
	protected Color innerColor;
	protected JButton btnColor;
	protected JButton btnInnerColor;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			DlgCircle dialog = new DlgCircle();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DlgCircle() {
		setTitle("Circle");
		setResizable(false);
		setModal(true);
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		GridBagLayout gbl_contentPanel = new GridBagLayout();
		gbl_contentPanel.columnWidths = new int[] { 213, 10, 0, 0 };
		gbl_contentPanel.rowHeights = new int[] { 10, 0, 0, 0, 0, 0, 0 };
		gbl_contentPanel.columnWeights = new double[] { 0.0, 0.0, 1.0, Double.MIN_VALUE };
		gbl_contentPanel.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE };
		contentPanel.setLayout(gbl_contentPanel);
		{
			JPanel panel = new JPanel();
			GridBagConstraints gbc_panel = new GridBagConstraints();
			gbc_panel.insets = new Insets(0, 0, 5, 5);
			gbc_panel.anchor = GridBagConstraints.NORTHWEST;
			gbc_panel.gridx = 1;
			gbc_panel.gridy = 0;
			contentPanel.add(panel, gbc_panel);
		}
		{
			JLabel lblXc = new JLabel("X coordinate:");
			GridBagConstraints gbc_lblXc = new GridBagConstraints();
			gbc_lblXc.insets = new Insets(0, 0, 5, 5);
			gbc_lblXc.gridx = 0;
			gbc_lblXc.gridy = 1;
			contentPanel.add(lblXc, gbc_lblXc);
		}
		{
			txtXc = new JTextField();
			GridBagConstraints gbc_txtXc = new GridBagConstraints();
			gbc_txtXc.insets = new Insets(0, 0, 5, 0);
			gbc_txtXc.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtXc.gridx = 2;
			gbc_txtXc.gridy = 1;
			contentPanel.add(txtXc, gbc_txtXc);
			txtXc.setColumns(10);
		}
		{
			JLabel lblYc = new JLabel("Y coordinate:");
			GridBagConstraints gbc_lblYc = new GridBagConstraints();
			gbc_lblYc.insets = new Insets(0, 0, 5, 5);
			gbc_lblYc.gridx = 0;
			gbc_lblYc.gridy = 2;
			contentPanel.add(lblYc, gbc_lblYc);
		}
		{
			txtYc = new JTextField();
			GridBagConstraints gbc_txtYc = new GridBagConstraints();
			gbc_txtYc.insets = new Insets(0, 0, 5, 0);
			gbc_txtYc.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtYc.gridx = 2;
			gbc_txtYc.gridy = 2;
			contentPanel.add(txtYc, gbc_txtYc);
			txtYc.setColumns(10);
		}
		{
			JLabel lblRadiusC = new JLabel("Radius:");
			GridBagConstraints gbc_lblRadiusC = new GridBagConstraints();
			gbc_lblRadiusC.insets = new Insets(0, 0, 5, 5);
			gbc_lblRadiusC.gridx = 0;
			gbc_lblRadiusC.gridy = 3;
			contentPanel.add(lblRadiusC, gbc_lblRadiusC);
		}
		{
			txtRadiusC = new JTextField();
			GridBagConstraints gbc_txtRadiusC = new GridBagConstraints();
			gbc_txtRadiusC.insets = new Insets(0, 0, 5, 0);
			gbc_txtRadiusC.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtRadiusC.gridx = 2;
			gbc_txtRadiusC.gridy = 3;
			contentPanel.add(txtRadiusC, gbc_txtRadiusC);
			txtRadiusC.setColumns(10);
		}
		{
			btnColor = new JButton("Color");
			btnColor.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					color = JColorChooser.showDialog(null, "Choose a color", Color.BLUE);
					btnColor.setBackground(color);
				}
			});
			GridBagConstraints gbc_btnColor = new GridBagConstraints();
			gbc_btnColor.insets = new Insets(0, 0, 0, 5);
			gbc_btnColor.gridx = 0;
			gbc_btnColor.gridy = 5;
			contentPanel.add(btnColor, gbc_btnColor);
		}
		{
			btnInnerColor = new JButton("Inner Color");
			btnInnerColor.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					innerColor = JColorChooser.showDialog(null, "Choose a color", Color.BLUE);
					btnInnerColor.setBackground(innerColor);
				}
			});
			GridBagConstraints gbc_btnInnerColor = new GridBagConstraints();
			gbc_btnInnerColor.gridx = 2;
			gbc_btnInnerColor.gridy = 5;
			contentPanel.add(btnInnerColor, gbc_btnInnerColor);
		}
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("OK");
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						try {
							if (txtXc.getText().trim().isEmpty() || txtYc.getText().trim().isEmpty()
									|| txtRadiusC.getText().trim().isEmpty()) {
								isOk = false;
								setVisible(true);
								JOptionPane.showMessageDialog(null, "You must to enter all values!");
							} else if (Integer.parseInt(txtXc.getText().toString()) <= 0
									|| Integer.parseInt(txtYc.getText().toString()) <= 0
									|| Integer.parseInt(txtRadiusC.getText().toString()) <= 0) {
								JOptionPane.showMessageDialog(null, "You must to enter positive numbers!");
							} else {
								isOk = true;
								dispose();
							}
						} catch (Exception e2) {
							JOptionPane.showMessageDialog(null, "You must to enter numbers!");
						}
					}
				});
				okButton.setActionCommand("OK");
				buttonPane.add(okButton);
				getRootPane().setDefaultButton(okButton);
			}
			{
				JButton cancelButton = new JButton("Cancel");
				cancelButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						dispose();
					}
				});
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}
	}

	public JTextField getTxtXc() {
		return txtXc;
	}

	public void setTxtXc(JTextField txtXc) {
		this.txtXc = txtXc;
	}

	public JTextField getTxtYc() {
		return txtYc;
	}

	public void setTxtYc(JTextField txtYc) {
		this.txtYc = txtYc;
	}

	public JTextField getTxtRadiusC() {
		return txtRadiusC;
	}

	public void setTxtRadiusC(JTextField txtRadiusC) {
		this.txtRadiusC = txtRadiusC;
	}

	public boolean isOk() {
		return isOk;
	}

	public void setOk(boolean isOk) {
		this.isOk = isOk;
	}

	public Color getColor() {
		return color;
	}

	public void setColor(Color color) {
		this.color = color;
	}

	public Color getInnerColor() {
		return innerColor;
	}

	public void setInnerColor(Color innerColor) {
		this.innerColor = innerColor;
	}

	public JButton getBtnColor() {
		return btnColor;
	}

	public void setBtnColor(JButton btnColor) {
		this.btnColor = btnColor;
	}

	public JButton getBtnInnerColor() {
		return btnInnerColor;
	}

	public void setBtnInnerColor(JButton btnInnerColor) {
		this.btnInnerColor = btnInnerColor;
	}

}
