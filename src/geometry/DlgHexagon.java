package geometry;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class DlgHexagon extends JDialog {

	private static final long serialVersionUID = 1L;

	private final JPanel contentPanel = new JPanel();

	protected JTextField txtXh;
	protected JTextField txtYh;
	protected JTextField txtRadiusH;
	protected boolean isOk;
	protected Color color;
	protected Color innerColor;
	protected JButton btnColor;
	protected JButton btnInnerColor;

	public DlgHexagon() {
		setTitle("Hexagon");
		color = Color.BLACK;
		innerColor = Color.WHITE;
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
			JLabel lblXh = new JLabel("X coordinate:");
			GridBagConstraints gbc_lblXh = new GridBagConstraints();
			gbc_lblXh.insets = new Insets(0, 0, 5, 5);
			gbc_lblXh.gridx = 0;
			gbc_lblXh.gridy = 1;
			contentPanel.add(lblXh, gbc_lblXh);
		}
		{
			txtXh = new JTextField();
			GridBagConstraints gbc_txtXh = new GridBagConstraints();
			gbc_txtXh.insets = new Insets(0, 0, 5, 0);
			gbc_txtXh.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtXh.gridx = 2;
			gbc_txtXh.gridy = 1;
			contentPanel.add(txtXh, gbc_txtXh);
			txtXh.setColumns(10);
		}
		{
			JLabel lblYh = new JLabel("Y coordinate:");
			GridBagConstraints gbc_lblYh = new GridBagConstraints();
			gbc_lblYh.insets = new Insets(0, 0, 5, 5);
			gbc_lblYh.gridx = 0;
			gbc_lblYh.gridy = 2;
			contentPanel.add(lblYh, gbc_lblYh);
		}
		{
			txtYh = new JTextField();
			GridBagConstraints gbc_txtYh = new GridBagConstraints();
			gbc_txtYh.insets = new Insets(0, 0, 5, 0);
			gbc_txtYh.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtYh.gridx = 2;
			gbc_txtYh.gridy = 2;
			contentPanel.add(txtYh, gbc_txtYh);
			txtYh.setColumns(10);
		}
		{
			JLabel lblRadiusH = new JLabel("Radius:");
			GridBagConstraints gbc_lblRadiusH = new GridBagConstraints();
			gbc_lblRadiusH.insets = new Insets(0, 0, 5, 5);
			gbc_lblRadiusH.gridx = 0;
			gbc_lblRadiusH.gridy = 3;
			contentPanel.add(lblRadiusH, gbc_lblRadiusH);
		}
		{
			txtRadiusH = new JTextField();
			GridBagConstraints gbc_txtRadiusH = new GridBagConstraints();
			gbc_txtRadiusH.insets = new Insets(0, 0, 5, 0);
			gbc_txtRadiusH.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtRadiusH.gridx = 2;
			gbc_txtRadiusH.gridy = 3;
			contentPanel.add(txtRadiusH, gbc_txtRadiusH);
			txtRadiusH.setColumns(10);
		}
		{
			btnColor = new JButton("Color");
			btnColor.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					Color chosenColor = JColorChooser.showDialog(
							DlgHexagon.this,
							"Choose outline color",
							btnColor.getBackground());

					if (chosenColor != null) {
						color = chosenColor;
						btnColor.setBackground(chosenColor);
					}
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
					Color chosenColor = JColorChooser.showDialog(
							DlgHexagon.this,
							"Choose inner color",
							btnInnerColor.getBackground());

					if (chosenColor != null) {
						innerColor = chosenColor;
						btnInnerColor.setBackground(chosenColor);
					}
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
							if (txtXh.getText().trim().isEmpty()
									|| txtYh.getText().trim().isEmpty()
									|| txtRadiusH.getText().trim().isEmpty()) {
								isOk = false;
								JOptionPane.showMessageDialog(null, "You must enter all values!");
							} else if (Integer.parseInt(txtXh.getText()) <= 0
									|| Integer.parseInt(txtYh.getText()) <= 0
									|| Integer.parseInt(txtRadiusH.getText()) <= 0) {
								JOptionPane.showMessageDialog(null, "You must enter positive numbers!");
							} else {
								isOk = true;
								dispose();
							}
						} catch (Exception ex) {
							JOptionPane.showMessageDialog(null, "You must enter numbers!");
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

	public JTextField getTxtXh() {
		return txtXh;
	}

	public void setTxtXh(JTextField txtXh) {
		this.txtXh = txtXh;
	}

	public JTextField getTxtYh() {
		return txtYh;
	}

	public void setTxtYh(JTextField txtYh) {
		this.txtYh = txtYh;
	}

	public JTextField getTxtRadiusH() {
		return txtRadiusH;
	}

	public void setTxtRadiusH(JTextField txtRadiusH) {
		this.txtRadiusH = txtRadiusH;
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