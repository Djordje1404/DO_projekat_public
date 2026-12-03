package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.File;
import java.util.List;

import java.awt.FlowLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JToggleButton;
import javax.swing.JToolBar;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;

import controller.DrawingController;
import model.DrawingModel;
import observer.CommandObserver;
import observer.LogObserver;
import observer.SelectionObserver;

public class FrmDrawing extends JFrame implements SelectionObserver, CommandObserver, LogObserver {

	private static final long serialVersionUID = 1L;
	
	private JPanel contentPane;
	private JTextArea txtLog;
	
	private DrawingModel model;
	private DrawingView view;
	private DrawingController controller;
	
	private final ButtonGroup btnGroup = new ButtonGroup();
	private final ButtonGroup btnGroup2 = new ButtonGroup();
	
	private JToggleButton tglbtnPoint;
	private JToggleButton tglbtnLine;
	private JToggleButton tglbtnRectangle;
	private JToggleButton tglbtnHexagon;
	private JToggleButton tglbtnCircle;
	private JToggleButton tglbtnDonut;
	private JToggleButton tglbtnSelection;
	private JButton btnDelete;
	private JButton btnModify;

	private JButton btnOutlineColor;
	private JButton btnInnerColor;
	private JButton btnUndo;
	private JButton btnRedo;
	private JButton btnSaveLog;
	private JButton btnSaveDrawing;
	private JButton btnLoadLog;
	private JButton btnLoadDrawing;
	private JButton btnNext;
	private JButton btnToFront;
	private JButton btnToBack;
	private JButton btnBringToFront;
	private JButton btnBringToBack;
	
	/**
	 * Create the frame.
	 */
	public FrmDrawing() {
		setTitle("Radivojsic Djordje IT53-2020");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1280, 720);
		
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);

		contentPane.setBackground(new Color(238, 238, 238));
		
		model = new DrawingModel();
		view = new DrawingView(model);
		controller = new DrawingController(model, view);
		
		model.addSelectionObserver(this);
		controller.setCommandObserver(this);
		
		view.addMouseListener(controller);

		JPanel mainPanel = new JPanel(new BorderLayout(0, 0));
		mainPanel.setBackground(new Color(238, 238, 238));
		contentPane.add(mainPanel, BorderLayout.CENTER);

		txtLog = new JTextArea();
		txtLog.setEditable(false);
		txtLog.setRows(8);

		JScrollPane scrollPaneLog = new JScrollPane(txtLog);
		contentPane.add(scrollPaneLog, BorderLayout.SOUTH);

		controller.setLogObserver(this);

		JPanel pnlNorth = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 8));
		pnlNorth.setBackground(Color.decode("#003445"));
		pnlNorth.setBorder(new EmptyBorder(5, 0, 5, 0));
		mainPanel.add(pnlNorth, BorderLayout.NORTH);

		mainPanel.add(view, BorderLayout.CENTER);

		JToolBar topToolBar = new JToolBar();
		topToolBar.setFloatable(false);
		topToolBar.setBackground(Color.decode("#003445"));
		topToolBar.setBorderPainted(false);
		topToolBar.setBorder(null);
		topToolBar.setOpaque(true);
		topToolBar.setMargin(new Insets(0, 0, 0, 0));

		pnlNorth.add(topToolBar);

		tglbtnSelection = new JToggleButton("Select");
		tglbtnSelection.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				if (tglbtnSelection.isSelected()) {
					controller.setCurrentTool(7);
					btnGroup.clearSelection();
				}
			}
		});
		tglbtnSelection.setBackground(new Color(250, 250, 210));
		topToolBar.add(tglbtnSelection);
		
		btnDelete = new JButton("Delete");
		btnDelete.addActionListener(e -> {
			controller.deleteSelected();
			btnGroup.clearSelection();
			btnGroup2.clearSelection();
			controller.setCurrentTool(0);
		});
		btnDelete.setBackground(new Color(250, 250, 210));
		topToolBar.add(btnDelete);
		
		btnModify = new JButton("Modify");
		btnModify.setBackground(new Color(250, 250, 210));
		btnModify.addActionListener(e -> {
			controller.modifySelected();
			btnGroup.clearSelection();
			btnGroup2.clearSelection();
			controller.setCurrentTool(0);
		});
		topToolBar.add(btnModify);
		topToolBar.addSeparator(new Dimension(15,0));
		
		btnDelete.setEnabled(false);
		btnModify.setEnabled(false);
		
		btnToFront = new JButton("To Front");
		btnToFront.addActionListener(e -> controller.toFront());
		topToolBar.add(btnToFront);
		
		btnToBack = new JButton("To Back");
		btnToBack.addActionListener(e -> controller.toBack());
		topToolBar.add(btnToBack);
		
		btnBringToFront = new JButton("Bring To Front");
		btnBringToFront.addActionListener(e -> controller.bringToFront());
		topToolBar.add(btnBringToFront);
		
		btnBringToBack = new JButton("Bring To Back");
		btnBringToBack.addActionListener(e -> controller.bringToBack());
		topToolBar.add(btnBringToBack);
		topToolBar.addSeparator(new Dimension(15,0));
		
		btnToFront.setEnabled(false);
		btnToBack.setEnabled(false);
		btnBringToFront.setEnabled(false);
		btnBringToBack.setEnabled(false);
		
		btnUndo = new JButton("Undo");
		btnUndo.setBackground(Color.decode("#FFD6A5"));
		btnUndo.addActionListener(e -> {
			controller.undo();
		});
		topToolBar.add(btnUndo);
		
		btnRedo = new JButton("Redo");
		btnRedo.setBackground(Color.decode("#F4B183"));
		btnRedo.addActionListener(e -> {
			controller.redo();
		});
		topToolBar.add(btnRedo);
		
		btnNext = new JButton("Next");
		btnNext.setEnabled(false);
		btnNext.addActionListener(e -> {
			try {
				controller.executeNextLoadedLogEntry();
				updateReplayButtons();
			} catch(Exception ex) {
				JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
			}
		});
		topToolBar.add(btnNext);
		topToolBar.addSeparator(new Dimension(15,0));
		
		btnSaveLog = new JButton("Save Log");
		btnSaveLog.setBackground(Color.decode("#86C494"));
		btnSaveLog.addActionListener(e -> {
			File file = chooseFileToSave("Save log", "txt", "Text files (*.txt)");
			if(file != null) {
				try {
					controller.saveLog(file);
					JOptionPane.showMessageDialog(this, "Log was saved successfully.");
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		topToolBar.add(btnSaveLog);
		
		btnSaveDrawing = new JButton("Save Drawing");
		btnSaveDrawing.setBackground(Color.decode("#86C494"));
		btnSaveDrawing.addActionListener(e -> {
			File file = chooseFileToSave("Save drawing", "ser", "Serialized files (*.ser)");
			if(file != null) {
				try {
					controller.saveDrawing(file);
					JOptionPane.showMessageDialog(this, "Drawing was saved successfully.");
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		topToolBar.add(btnSaveDrawing);
		
		btnLoadLog = new JButton("Load Log");
		btnLoadLog.setBackground(Color.decode("#639970"));
		btnLoadLog.addActionListener(e -> {
			File file = chooseFileToOpen("Load log", "txt", "Text files (*.txt)");
			if(file != null) {
				try {
					controller.loadLog(file);
					updateReplayButtons();
					JOptionPane.showMessageDialog(this, "Log was loaded successfully.");
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		topToolBar.add(btnLoadLog);
		
		btnLoadDrawing = new JButton("Load Drawing");
		btnLoadDrawing.setBackground(Color.decode("#639970"));
		btnLoadDrawing.addActionListener(e -> {
			File file = chooseFileToOpen("Load drawing", "ser", "Serialized files (*.ser)");
			if(file != null) {
				try {
					controller.loadDrawing(file);
					updateReplayButtons();
					JOptionPane.showMessageDialog(this, "Drawing was loaded successfully.");
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		topToolBar.add(btnLoadDrawing);
		topToolBar.addSeparator(new Dimension(15,0));
		
		btnOutlineColor = new JButton("Outline color");
		btnOutlineColor.setBackground(controller.getCurrentOutlineColor());
		btnOutlineColor.addActionListener(e -> {
			Color chosenColor = JColorChooser.showDialog(
					null,
					"Choose outline color",
					controller.getCurrentOutlineColor());
			
			if(chosenColor != null) {
				controller.setCurrentOutlineColor(chosenColor);
				btnOutlineColor.setBackground(chosenColor);
			}
		});
		topToolBar.add(btnOutlineColor);
		
		btnInnerColor = new JButton("Inner color");
		btnInnerColor.setBackground(controller.getCurrentInnerColor());
		btnInnerColor.addActionListener(e -> {
			Color chosenColor = JColorChooser.showDialog(
					null,
					"Choose inner color",
					controller.getCurrentInnerColor());
			
			if(chosenColor != null) {
				controller.setCurrentInnerColor(chosenColor);
				btnInnerColor.setBackground(chosenColor);
			}
		});
		topToolBar.add(btnInnerColor);

		JPanel pnlWest = new JPanel();
		pnlWest.setBackground(Color.decode("#003445"));
		pnlWest.setPreferredSize(new Dimension(92, 0));
		contentPane.add(pnlWest, BorderLayout.WEST);

		GridBagLayout gbl_pnlWest = new GridBagLayout();
		gbl_pnlWest.columnWidths = new int[] { 0 };
		gbl_pnlWest.rowHeights = new int[] { 0, 0, 0, 0, 0, 0, 0 };
		gbl_pnlWest.columnWeights = new double[] { 0.0 };
		gbl_pnlWest.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0 };
		pnlWest.setLayout(gbl_pnlWest);

		tglbtnPoint = new JToggleButton("Point");
		tglbtnPoint.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				if (tglbtnPoint.isSelected()) {
					controller.setCurrentTool(1);
					btnGroup2.clearSelection();
				}
			}
		});
		tglbtnPoint.setBackground(Color.decode("#A1CCD4"));
		GridBagConstraints gbc_tglbtnPoint = new GridBagConstraints();
		gbc_tglbtnPoint.fill = GridBagConstraints.HORIZONTAL;
		gbc_tglbtnPoint.insets = new Insets(83, 16, 20, 16);
		gbc_tglbtnPoint.gridx = 0;
		gbc_tglbtnPoint.gridy = 0;
		gbc_tglbtnPoint.anchor = GridBagConstraints.NORTH;
		pnlWest.add(tglbtnPoint, gbc_tglbtnPoint);

		tglbtnLine = new JToggleButton("Line");
		tglbtnLine.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				if (tglbtnLine.isSelected()) {
					controller.setCurrentTool(2);
					btnGroup2.clearSelection();
				}
			}
		});
		tglbtnLine.setBackground(Color.decode("#A1CCD4"));
		GridBagConstraints gbc_tglbtnLine = new GridBagConstraints();
		gbc_tglbtnLine.fill = GridBagConstraints.HORIZONTAL;
		gbc_tglbtnLine.insets = new Insets(0, 16, 20, 16);
		gbc_tglbtnLine.gridx = 0;
		gbc_tglbtnLine.gridy = 1;
		gbc_tglbtnLine.anchor = GridBagConstraints.NORTH;
		pnlWest.add(tglbtnLine, gbc_tglbtnLine);

		tglbtnRectangle = new JToggleButton("Rect");
		tglbtnRectangle.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				if (tglbtnRectangle.isSelected()) {
					controller.setCurrentTool(3);
					btnGroup2.clearSelection();
				}
			}
		});
		tglbtnRectangle.setBackground(Color.decode("#A1CCD4"));
		GridBagConstraints gbc_tglbtnRectangle = new GridBagConstraints();
		gbc_tglbtnRectangle.fill = GridBagConstraints.HORIZONTAL;
		gbc_tglbtnRectangle.insets = new Insets(0, 16, 20, 16);
		gbc_tglbtnRectangle.gridx = 0;
		gbc_tglbtnRectangle.gridy = 2;
		gbc_tglbtnRectangle.anchor = GridBagConstraints.NORTH;
		pnlWest.add(tglbtnRectangle, gbc_tglbtnRectangle);

		tglbtnCircle = new JToggleButton("Circle");
		tglbtnCircle.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				if (tglbtnCircle.isSelected()) {
					controller.setCurrentTool(4);
					btnGroup2.clearSelection();
				}
			}
		});
		tglbtnCircle.setBackground(Color.decode("#A1CCD4"));
		GridBagConstraints gbc_tglbtnCircle = new GridBagConstraints();
		gbc_tglbtnCircle.fill = GridBagConstraints.HORIZONTAL;
		gbc_tglbtnCircle.insets = new Insets(0, 16, 20, 16);
		gbc_tglbtnCircle.gridx = 0;
		gbc_tglbtnCircle.gridy = 3;
		gbc_tglbtnCircle.anchor = GridBagConstraints.NORTH;
		pnlWest.add(tglbtnCircle, gbc_tglbtnCircle);

		tglbtnDonut = new JToggleButton("Donut");
		tglbtnDonut.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				if (tglbtnDonut.isSelected()) {
					controller.setCurrentTool(5);
					btnGroup2.clearSelection();
				}
			}
		});
		tglbtnDonut.setBackground(Color.decode("#A1CCD4"));
		GridBagConstraints gbc_tglbtnDonut = new GridBagConstraints();
		gbc_tglbtnDonut.fill = GridBagConstraints.HORIZONTAL;
		gbc_tglbtnDonut.insets = new Insets(0, 16, 20, 16);
		gbc_tglbtnDonut.gridx = 0;
		gbc_tglbtnDonut.gridy = 4;
		gbc_tglbtnDonut.anchor = GridBagConstraints.NORTH;
		pnlWest.add(tglbtnDonut, gbc_tglbtnDonut);

		tglbtnHexagon = new JToggleButton("Hex");
		tglbtnHexagon.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				if (tglbtnHexagon.isSelected()) {
					controller.setCurrentTool(6);
					btnGroup2.clearSelection();
				}
			}
		});
		tglbtnHexagon.setBackground(Color.decode("#A1CCD4"));
		GridBagConstraints gbc_tglbtnHexagon = new GridBagConstraints();
		gbc_tglbtnHexagon.fill = GridBagConstraints.HORIZONTAL;
		gbc_tglbtnHexagon.insets = new Insets(0, 16, 20, 16);
		gbc_tglbtnHexagon.gridx = 0;
		gbc_tglbtnHexagon.gridy = 5;
		gbc_tglbtnHexagon.anchor = GridBagConstraints.NORTH;
		pnlWest.add(tglbtnHexagon, gbc_tglbtnHexagon);

		JPanel filler = new JPanel();
		filler.setOpaque(false);
		GridBagConstraints gbc_filler = new GridBagConstraints();
		gbc_filler.gridx = 0;
		gbc_filler.gridy = 6;
		gbc_filler.weighty = 1.0;
		gbc_filler.fill = GridBagConstraints.VERTICAL;
		pnlWest.add(filler, gbc_filler);
		
		btnGroup.add(tglbtnPoint);
		btnGroup.add(tglbtnLine);
		btnGroup.add(tglbtnRectangle);
		btnGroup.add(tglbtnCircle);
		btnGroup.add(tglbtnDonut);
		btnGroup.add(tglbtnHexagon);
		
		btnGroup2.add(tglbtnSelection);
		
		updateCommandButtons();
		updateCommandStackState(false, false);
		updateReplayButtons();
		updateZOrderButtons();
	}

	public JToggleButton getTglbtnPoint() {
		return tglbtnPoint;
	}

	public void setTglbtnPoint(JToggleButton tglbtnPoint) {
		this.tglbtnPoint = tglbtnPoint;
	}

	public JToggleButton getTglbtnLine() {
		return tglbtnLine;
	}

	public void setTglbtnLine(JToggleButton tglbtnLine) {
		this.tglbtnLine = tglbtnLine;
	}

	public JToggleButton getTglbtnRectangle() {
		return tglbtnRectangle;
	}

	public void setTglbtnRectangle(JToggleButton tglbtnRectangle) {
		this.tglbtnRectangle = tglbtnRectangle;
	}

	public JToggleButton getTglbtnCircle() {
		return tglbtnCircle;
	}

	public void setTglbtnCircle(JToggleButton tglbtnCircle) {
		this.tglbtnCircle = tglbtnCircle;
	}

	public JToggleButton getTglbtnDonut() {
		return tglbtnDonut;
	}

	public void setTglbtnDonut(JToggleButton tglbtnDonut) {
		this.tglbtnDonut = tglbtnDonut;
	}
	
	public JToggleButton getTglbtnHexagon() {
		return tglbtnHexagon;
	}

	public void setTglbtnHexagon(JToggleButton tglbtnHexagon) {
		this.tglbtnHexagon = tglbtnHexagon;
	}

	public ButtonGroup getBtnGroup() {
		return btnGroup;
	}

	public ButtonGroup getBtnGroup2() {
		return btnGroup2;
	}

	@Override
	public void updateSelectionState(int selectedCount) {
		btnDelete.setEnabled(selectedCount >= 1);
		btnModify.setEnabled(selectedCount == 1);
		updateZOrderButtons();
		
	}
	
	private void updateCommandButtons() {
		btnUndo.setEnabled(controller.canUndo());
		btnRedo.setEnabled(controller.canRedo());
	}
	
	@Override
	public void updateCommandStackState(boolean canUndo, boolean canRedo) {
		btnUndo.setEnabled(canUndo);
		btnRedo.setEnabled(canRedo);
	}
	
	@Override
	public void addLogEntry(String logEntry) {
		txtLog.append(logEntry + System.lineSeparator());
		txtLog.setCaretPosition(txtLog.getDocument().getLength());
	}
	
	@Override
	public void setLogEntries(List<String> logEntries) {
		clearLog();
		
		for(String entry : logEntries) {
			addLogEntry(entry);
		}
	}
	
	@Override
	public void clearLog() {
		txtLog.setText("");
	}
	
	private File chooseFileToSave(String dialogTitle, String extension, String description) {
		JFileChooser chooser = new JFileChooser();
		chooser.setDialogTitle(dialogTitle);
		chooser.setFileFilter(new FileNameExtensionFilter(description, extension));
		
		int result = chooser.showSaveDialog(this);
		if(result == JFileChooser.APPROVE_OPTION) {
			File file = chooser.getSelectedFile();
			return ensureExtension(file, extension);
		}
		
		return null;
	}
	
	private File chooseFileToOpen(String dialogTitle, String extension, String description) {
		JFileChooser chooser = new JFileChooser();
		chooser.setDialogTitle(dialogTitle);
		chooser.setFileFilter(new FileNameExtensionFilter(description, extension));
		
		int result = chooser.showOpenDialog(this);
		if(result == JFileChooser.APPROVE_OPTION) {
			return chooser.getSelectedFile();
		}
		
		return null;
	}
	
	private File ensureExtension(File file, String extension) {
		String filePath = file.getAbsolutePath();
		
		if(!filePath.toLowerCase().endsWith("." + extension.toLowerCase())) {
			file = new File(filePath + "." + extension);
		}
		
		return file;
	}
	
	private void updateReplayButtons() {
		btnNext.setEnabled(controller.canReplayNext());
	}
	
	private void updateZOrderButtons() {
		btnToFront.setEnabled(controller.canToFront());
		btnToBack.setEnabled(controller.canToBack());
		btnBringToFront.setEnabled(controller.canBringToFront());
		btnBringToBack.setEnabled(controller.canBringToBack());
	}

}
