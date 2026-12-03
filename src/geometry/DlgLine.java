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

public class DlgLine extends JDialog {

	private final JPanel contentPanel = new JPanel();
	protected JTextField txtXsp;
	protected JTextField txtYsp;
	protected JTextField txtXep;
	protected JTextField txtYep;
	protected boolean isOk;
	protected Color color;
	protected JButton btnColor;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			DlgLine dialog = new DlgLine();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DlgLine() {
		setTitle("Line");
		setResizable(false);
		color = Color.BLACK;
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
			JLabel lblXsp = new JLabel("X coordinate of start point:");
			GridBagConstraints gbc_lblXsp = new GridBagConstraints();
			gbc_lblXsp.insets = new Insets(0, 0, 5, 5);
			gbc_lblXsp.gridx = 0;
			gbc_lblXsp.gridy = 1;
			contentPanel.add(lblXsp, gbc_lblXsp);
		}
		{
			txtXsp = new JTextField();
			GridBagConstraints gbc_txtXsp = new GridBagConstraints();
			gbc_txtXsp.insets = new Insets(0, 0, 5, 0);
			gbc_txtXsp.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtXsp.gridx = 2;
			gbc_txtXsp.gridy = 1;
			contentPanel.add(txtXsp, gbc_txtXsp);
			txtXsp.setColumns(10);
		}
		{
			JLabel lblYsp = new JLabel("Y coordinate of start point:");
			GridBagConstraints gbc_lblYsp = new GridBagConstraints();
			gbc_lblYsp.insets = new Insets(0, 0, 5, 5);
			gbc_lblYsp.gridx = 0;
			gbc_lblYsp.gridy = 2;
			contentPanel.add(lblYsp, gbc_lblYsp);
		}
		{
			txtYsp = new JTextField();
			GridBagConstraints gbc_txtYsp = new GridBagConstraints();
			gbc_txtYsp.insets = new Insets(0, 0, 5, 0);
			gbc_txtYsp.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtYsp.gridx = 2;
			gbc_txtYsp.gridy = 2;
			contentPanel.add(txtYsp, gbc_txtYsp);
			txtYsp.setColumns(10);
		}
		{
			JLabel lblXep = new JLabel("X coordinate of end point:");
			GridBagConstraints gbc_lblXep = new GridBagConstraints();
			gbc_lblXep.insets = new Insets(0, 0, 5, 5);
			gbc_lblXep.gridx = 0;
			gbc_lblXep.gridy = 3;
			contentPanel.add(lblXep, gbc_lblXep);
		}
		{
			txtXep = new JTextField();
			GridBagConstraints gbc_txtXep = new GridBagConstraints();
			gbc_txtXep.insets = new Insets(0, 0, 5, 0);
			gbc_txtXep.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtXep.gridx = 2;
			gbc_txtXep.gridy = 3;
			contentPanel.add(txtXep, gbc_txtXep);
			txtXep.setColumns(10);
		}
		{
			JLabel lblYep = new JLabel("Y coordinate of end point:");
			GridBagConstraints gbc_lblYep = new GridBagConstraints();
			gbc_lblYep.insets = new Insets(0, 0, 5, 5);
			gbc_lblYep.gridx = 0;
			gbc_lblYep.gridy = 4;
			contentPanel.add(lblYep, gbc_lblYep);
		}
		{
			txtYep = new JTextField();
			GridBagConstraints gbc_txtYep = new GridBagConstraints();
			gbc_txtYep.insets = new Insets(0, 0, 5, 0);
			gbc_txtYep.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtYep.gridx = 2;
			gbc_txtYep.gridy = 4;
			contentPanel.add(txtYep, gbc_txtYep);
			txtYep.setColumns(10);
		}
		{
			btnColor = new JButton("Color");
			btnColor.setBackground(color);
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
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("OK");
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						try {
							if (txtXsp.getText().trim().isEmpty() || txtXep.getText().trim().isEmpty()
									|| txtYsp.getText().trim().isEmpty() || txtYep.getText().trim().isEmpty()) {
								isOk = false;
								setVisible(true);
								JOptionPane.showMessageDialog(null, "You must to enter all values!");
							} else if (Integer.parseInt(txtXsp.getText().toString()) <= 0
									|| Integer.parseInt(txtYsp.getText().toString()) <= 0
									|| Integer.parseInt(txtXep.getText().toString()) <= 0
									|| Integer.parseInt(txtYep.getText().toString()) <= 0) {
								JOptionPane.showMessageDialog(null, "You must to enter positive numbers!");
							} else {
								isOk = true;
								dispose();
							}
						} catch (Exception e5) {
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

	public JTextField getTxtXsp() {
		return txtXsp;
	}

	public void setTxtXsp(JTextField txtXsp) {
		this.txtXsp = txtXsp;
	}

	public JTextField getTxtYsp() {
		return txtYsp;
	}

	public void setTxtYsp(JTextField txtYsp) {
		this.txtYsp = txtYsp;
	}

	public JTextField getTxtXep() {
		return txtXep;
	}

	public void setTxtXep(JTextField txtXep) {
		this.txtXep = txtXep;
	}

	public JTextField getTxtYep() {
		return txtYep;
	}

	public void setTxtYep(JTextField txtYep) {
		this.txtYep = txtYep;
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

	public JPanel getContentPanel() {
		return contentPanel;
	}

	public JButton getBtnColor() {
		return btnColor;
	}

	public void setBtnColor(JButton btnColor) {
		this.btnColor = btnColor;
	}

}
