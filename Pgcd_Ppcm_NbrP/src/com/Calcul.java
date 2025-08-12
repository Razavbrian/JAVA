package com;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Calcul {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SwingUtilities.invokeLater(Calcul::new);

	}
	public Calcul() {
		JFrame frame = new JFrame("Calcul");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(400, 200);
		frame.setLayout(new GridLayout(3, 1));
		
		JTextField numberField = new JTextField();
		frame.add(numberField);
		
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new GridLayout(1, 4));
		
		JButton pgcdButton = new JButton("PGCD");
		JButton ppcmButton = new JButton("PPCM");
		JButton primeButton = new JButton("Nombre Premier");
		JButton factorialButton = new JButton("Factoriel");
		
		buttonPanel.add(pgcdButton);
		buttonPanel.add(ppcmButton);
		buttonPanel.add(primeButton);
		buttonPanel.add(factorialButton);
		
		frame.add(buttonPanel);
		
		JTextArea resultArea = new JTextArea();
		resultArea.setEditable(false);
		frame.add(resultArea);
		
		pgcdButton.addActionListener(e-> {
			try {
				int number1 = Integer.parseInt(numberField.getText());
				int number2 = Integer.parseInt(JOptionPane.showInputDialog(frame, "Entrez le deuxième nombre : "));
				int result = Operations.pgcd(number1, number2);
				ResultDialog.showResult("PGCD : " + result, frame);
			}catch(NumberFormatException ex) {
				JOptionPane.showMessageDialog(frame, "Veuillez entrer un nombre valide.", "Erreur", JOptionPane.ERROR_MESSAGE);	
			}
		});
		
		ppcmButton.addActionListener(e-> {
			try {
				int number1 = Integer.parseInt(numberField.getText());
				int number2 = Integer.parseInt(JOptionPane.showInputDialog(frame, "Entrez le deuxième nombre : "));
				int result = Operations.pgcd(number1, number2);
				ResultDialog.showResult("PPCM : " + result, frame);
			}catch(NumberFormatException ex) {
				JOptionPane.showMessageDialog(frame, "Veuillez entrer un nombre valide.", "Erreur", JOptionPane.ERROR_MESSAGE);	
			}
		});
		
		primeButton.addActionListener(e-> {
			int number = Integer.parseInt(numberField.getText());
			boolean result = Operations.isPrime(number);
			ResultDialog.showResult(result ? "Est un nombre premier" : "N'est pas un nombre premier", frame);
		});
		factorialButton.addActionListener(e-> {
			int number = Integer.parseInt(numberField.getText());
			long result = Operations.factorial(number);
			ResultDialog.showResult(result, frame);
		});
		
		frame.setVisible(true);
	}
	

}
