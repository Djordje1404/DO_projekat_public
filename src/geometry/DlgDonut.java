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

public class DlgDonut extends JDialog {

	private final JPanel contentPanel = new JPanel();
	protected JTextField txtXd;
	protected JTextField txtYd;
	protected JTextField txtInnerRadiusD;
	protected JTextField txtRadiusD;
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
			DlgDonut dialog = new DlgDonut();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DlgDonut() {
		setTitle("Donut");
		color = Color.BLACK;
		innerColor = color.BLACK;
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
			JLabel lblXd = new JLabel("X coordinate:");
			GridBagConstraints gbc_lblXd = new GridBagConstraints();
			gbc_lblXd.insets = new Insets(0, 0, 5, 5);
			gbc_lblXd.gridx = 0;
			gbc_lblXd.gridy = 1;
			contentPanel.add(lblXd, gbc_lblXd);
		}
		{
			txtXd = new JTextField();
			GridBagConstraints gbc_txtXd = new GridBagConstraints();
			gbc_txtXd.insets = new Insets(0, 0, 5, 0);
			gbc_txtXd.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtXd.gridx = 2;
			gbc_txtXd.gridy = 1;
			contentPanel.add(txtXd, gbc_txtXd);
			txtXd.setColumns(10);
		}
		{
			JLabel lblYd = new JLabel("Y coordinate:");
			GridBagConstraints gbc_lblYd = new GridBagConstraints();
			gbc_lblYd.insets = new Insets(0, 0, 5, 5);
			gbc_lblYd.gridx = 0;
			gbc_lblYd.gridy = 2;
			contentPanel.add(lblYd, gbc_lblYd);
		}
		{
			txtYd = new JTextField();
			GridBagConstraints gbc_txtYd = new GridBagConstraints();
			gbc_txtYd.insets = new Insets(0, 0, 5, 0);
			gbc_txtYd.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtYd.gridx = 2;
			gbc_txtYd.gridy = 2;
			contentPanel.add(txtYd, gbc_txtYd);
			txtYd.setColumns(10);
		}
		{
			JLabel lblInnerRadiusD = new JLabel("Inner Radius:");
			GridBagConstraints gbc_lblInnerRadiusD = new GridBagConstraints();
			gbc_lblInnerRadiusD.insets = new Insets(0, 0, 5, 5);
			gbc_lblInnerRadiusD.gridx = 0;
			gbc_lblInnerRadiusD.gridy = 3;
			contentPanel.add(lblInnerRadiusD, gbc_lblInnerRadiusD);
		}
		{
			txtInnerRadiusD = new JTextField();
			GridBagConstraints gbc_txtInnerRadiusD = new GridBagConstraints();
			gbc_txtInnerRadiusD.insets = new Insets(0, 0, 5, 0);
			gbc_txtInnerRadiusD.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtInnerRadiusD.gridx = 2;
			gbc_txtInnerRadiusD.gridy = 3;
			contentPanel.add(txtInnerRadiusD, gbc_txtInnerRadiusD);
			txtInnerRadiusD.setColumns(10);
		}
		{
			JLabel lblRadiusD = new JLabel("Radius:");
			GridBagConstraints gbc_lblRadiusD = new GridBagConstraints();
			gbc_lblRadiusD.insets = new Insets(0, 0, 5, 5);
			gbc_lblRadiusD.gridx = 0;
			gbc_lblRadiusD.gridy = 4;
			contentPanel.add(lblRadiusD, gbc_lblRadiusD);
		}
		{
			txtRadiusD = new JTextField();
			GridBagConstraints gbc_txtRadiusD = new GridBagConstraints();
			gbc_txtRadiusD.insets = new Insets(0, 0, 5, 0);
			gbc_txtRadiusD.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtRadiusD.gridx = 2;
			gbc_txtRadiusD.gridy = 4;
			contentPanel.add(txtRadiusD, gbc_txtRadiusD);
			txtRadiusD.setColumns(10);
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
			btnInnerColor = new JButton("Inner color");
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
							if (txtXd.getText().trim().isEmpty() || txtYd.getText().trim().isEmpty()
									|| txtRadiusD.getText().trim().isEmpty()
									|| txtInnerRadiusD.getText().trim().isEmpty()) {
								isOk = false;
								setVisible(true);
								JOptionPane.showMessageDialog(null, "You must to enter all values!");
							} else if (Integer.parseInt(txtXd.getText().toString()) <= 0
									|| Integer.parseInt(txtYd.getText().toString()) <= 0
									|| Integer.parseInt(txtRadiusD.getText().toString()) <= 0
									|| Integer.parseInt(txtInnerRadiusD.getText().toString()) <= 0) {
								JOptionPane.showMessageDialog(null, "You must to enter positive numbers!");
							} else if (Integer.parseInt(txtRadiusD.getText().toString()) <= Integer
									.parseInt(txtInnerRadiusD.getText().toString())) {
								JOptionPane.showMessageDialog(null, "The radius cannot be less then the inner radius!");
							} else {
								isOk = true;
								dispose();
							}
						} catch (Exception e3) {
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

	public JTextField getTxtXd() {
		return txtXd;
	}

	public void setTxtXd(JTextField txtXd) {
		this.txtXd = txtXd;
	}

	public JTextField getTxtYd() {
		return txtYd;
	}

	public void setTxtYd(JTextField txtYd) {
		this.txtYd = txtYd;
	}

	public JTextField getTxtInnerRadiusD() {
		return txtInnerRadiusD;
	}

	public void setTxtInnerRadiusD(JTextField txtInnerRadiusD) {
		this.txtInnerRadiusD = txtInnerRadiusD;
	}

	public JTextField getTxtRadiusD() {
		return txtRadiusD;
	}

	public void setTxtRadiusD(JTextField txtRadiusD) {
		this.txtRadiusD = txtRadiusD;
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
