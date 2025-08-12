package com;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;

public class ResultDialog {

	public static void showResult(Object result, JFrame parentFrame) {
		// TODO Auto-generated method stub
		JDialog resultDialog = new JDialog(parentFrame, "Résultat", true);
		resultDialog.setSize(300, 150);
		resultDialog.setLayout(new BorderLayout());
		
		JTextArea resultArea = new JTextArea(result.toString());
		resultArea.setEditable(false);
		resultDialog.add(resultArea, BorderLayout.CENTER);
		
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new GridLayout(1, 2));
		
		JButton validateButton = new JButton("Valider");
		validateButton.addActionListener(e-> resultDialog.dispose());
		buttonPanel.add(validateButton);
		
		JButton recalculateButton = new JButton("Recalculer");
		recalculateButton.addActionListener(e-> resultDialog.dispose());
		buttonPanel.add(recalculateButton);
		
		resultDialog.add(buttonPanel, BorderLayout.SOUTH);
		
		resultDialog.setLocationRelativeTo(parentFrame);
		resultDialog.setVisible(true);
	}

}
