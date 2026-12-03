package app;

import java.awt.EventQueue;

import view.FrmDrawing;

public class DrawingApp {

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FrmDrawing frame = new FrmDrawing();
					frame.setResizable(false);
					frame.setSize(1280, 610);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
}
