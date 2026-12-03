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

public class DlgPoint extends JDialog {

	private final JPanel contentPanel = new JPanel();
	protected JTextField txtXp;
	protected JTextField txtYp;
	protected boolean isOk;
	protected Color color;
	protected JButton btnColor;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			DlgPoint dialog = new DlgPoint();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DlgPoint() {
		setTitle("Point");
		setResizable(false);
		color = Color.BLACK;
		setModal(true);
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		GridBagLayout gbl_contentPanel = new GridBagLayout();
		gbl_contentPanel.columnWidths = new int[] { 213, 10, 0, 0 };
		gbl_contentPanel.rowHeights = new int[] { 10, 0, 0, 0, 0 };
		gbl_contentPanel.columnWeights = new double[] { 0.0, 0.0, 1.0, Double.MIN_VALUE };
		gbl_contentPanel.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE };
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
			JLabel lblXp = new JLabel("X coordinate:");
			GridBagConstraints gbc_lblXp = new GridBagConstraints();
			gbc_lblXp.insets = new Insets(0, 0, 5, 5);
			gbc_lblXp.gridx = 0;
			gbc_lblXp.gridy = 1;
			contentPanel.add(lblXp, gbc_lblXp);
		}
		{
			txtXp = new JTextField();
			GridBagConstraints gbc_txtXp = new GridBagConstraints();
			gbc_txtXp.insets = new Insets(0, 0, 5, 0);
			gbc_txtXp.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtXp.gridx = 2;
			gbc_txtXp.gridy = 1;
			contentPanel.add(txtXp, gbc_txtXp);
			txtXp.setColumns(10);
		}
		{
			JLabel lblYp = new JLabel("Y coordinate:");
			GridBagConstraints gbc_lblYp = new GridBagConstraints();
			gbc_lblYp.insets = new Insets(0, 0, 5, 5);
			gbc_lblYp.gridx = 0;
			gbc_lblYp.gridy = 2;
			contentPanel.add(lblYp, gbc_lblYp);
		}
		{
			txtYp = new JTextField();
			GridBagConstraints gbc_txtYp = new GridBagConstraints();
			gbc_txtYp.insets = new Insets(0, 0, 5, 0);
			gbc_txtYp.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtYp.gridx = 2;
			gbc_txtYp.gridy = 2;
			contentPanel.add(txtYp, gbc_txtYp);
			txtYp.setColumns(10);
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
			gbc_btnColor.gridy = 3;
			contentPanel.add(btnColor, gbc_btnColor);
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
							if (txtXp.getText().trim().isEmpty() || txtYp.getText().trim().isEmpty()) {
								isOk = false;
								setVisible(true);
								JOptionPane.showMessageDialog(null, "You must to enter all values!");
							} else if (Integer.parseInt(txtXp.getText().toString()) <= 0
									|| Integer.parseInt(txtYp.getText().toString()) <= 0) {
								JOptionPane.showMessageDialog(null, "You must to enter positive numbers!");
							} else {
								isOk = true;
								dispose();
							}
						} catch (Exception e4) {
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

	public JTextField getTxtXp() {
		return txtXp;
	}

	public void setTxtXp(JTextField txtXp) {
		this.txtXp = txtXp;
	}

	public JTextField getTxtYp() {
		return txtYp;
	}

	public void setTxtYp(JTextField txtYp) {
		this.txtYp = txtYp;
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

	public JButton getBtnColor() {
		return btnColor;
	}

	public void setBtnColor(JButton btnColor) {
		this.btnColor = btnColor;
	}

}
