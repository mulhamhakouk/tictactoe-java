package egenTutorial;
import java.awt.*;
import java.awt.event.*;
import java.awt.BorderLayout;
import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class MainFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	JLabel textLabel = new JLabel();
	JPanel textPanel= new JPanel();
	JPanel boardPanel = new JPanel();
	JPanel restartPanel = new JPanel();
	JButton restart = new JButton();
	JButton [][] board = new JButton[3][3];
	String playerX = "X";
	String playerO = "O";
	String currentPlayer = playerX;
	boolean gameOver = false;
	int turns = 0;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainFrame frame = new MainFrame();
					frame.setVisible(true);
					frame.setLocationRelativeTo(null);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MainFrame() {
		setTitle("Tic Tac Toe");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 600, 650);
		getContentPane().setLayout(new BorderLayout());
		
		restartPanel.setLayout(new BorderLayout());
		textPanel.setLayout(new BorderLayout());
		
		textLabel.setText("Tic Tac Toe");
		textLabel.setBackground(Color.darkGray);
		textLabel.setForeground(Color.white);
		textLabel.setFont(new Font("Arial", Font.BOLD, 50));
		textLabel.setHorizontalAlignment(JLabel.CENTER);
		textLabel.setOpaque(true);
		
		restart.setText("Reset");
		restart.setBackground(Color.darkGray);
		restart.setForeground(Color.white);
		restart.setFont(new Font("Arial", Font.BOLD, 50));
		restart.setHorizontalAlignment(JLabel.CENTER);
		restart.setOpaque(true);
		restart.setFocusPainted(false);
		restart.setEnabled(false);
		restart.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				for(int r=0;r<3;r++) {
					for(int k=0;k<3;k++) {
						board[r][k].setBackground(Color.darkGray);
						board[r][k].setText("");
						board[r][k].setForeground(Color.white);
					}
				}
				textLabel.setText("Tic Tac Toe");
				turns=0;
				gameOver = false;
				restart.setEnabled(false);
			}
		});
		textPanel.add(textLabel, BorderLayout.CENTER);
		restartPanel.add(restart, BorderLayout.CENTER);
		
		boardPanel.setLayout(new GridLayout(3,3));
		boardPanel.setBackground(Color.darkGray);
		
	    getContentPane().add(textPanel, BorderLayout.NORTH);
	    getContentPane().add(boardPanel, BorderLayout.CENTER);
	    getContentPane().add(restartPanel, BorderLayout.SOUTH);
	    
	    for (int r=0; r<3;r++) {
	    	for (int k=0; k<3;k++) {
	    		JButton tile = new JButton();
	    		board[r][k]= tile;
	    		boardPanel.add(tile);
	    		
	    		tile.setBackground(Color.darkGray);
	    		tile.setForeground(Color.white);
	    		tile.setFont(new Font("Arial", Font.BOLD, 120));
	    		tile.setFocusable(false);
	    		tile.addActionListener(new ActionListener() {
	    			public void actionPerformed(ActionEvent e) {
	    				if (gameOver) return; //If the game is over stop the listening
	    				JButton tile = (JButton) e.getSource();
	    				if(tile.getText().equals("")) {
		    				tile.setText(currentPlayer);
		    				turns++;
		    				checkWinner();
		    				if (!gameOver) {
			    				//If currentPlayer is playerX set it to playerO otherwise playerX
			    				currentPlayer = currentPlayer == playerX ? playerO : playerX;
			    				textLabel.setText(currentPlayer+":s turn");
		    				}
	    				}
	    			}
	    		});
	    	}
	    }
	}
    
    void checkWinner() {
    	//Horisontellt
    	for (int r=0;r<3;r++) {
    		if (board[r][0].getText().equals("")) continue;
    		if (board[r][0].getText().equals(board[r][1].getText()) && board[r][1].getText().equals(board[r][2].getText())) {
    			for (int i=0;i<3;i++) {
    				setWinner(board[r][i]);
    			}
    			gameOver = true;
    			restart.setEnabled(true);
    			return;
    		}
    	}
    	
    	//Vertikalt
    	for(int k=0;k<3;k++) {
    		if(board[0][k].getText().equals("")) continue;
    		if (board[0][k].getText().equals(board[1][k].getText()) && board[1][k].getText().equals(board[2][k].getText())) {
    			for (int i=0;i<3;i++) {
    				setWinner(board[i][k]);
    			}
    			gameOver = true;
    			restart.setEnabled(true);
    			return;
    		}
    	}
    	
    	//Diagonalt
    	if(board[0][0].getText().equals(board[1][1].getText()) && board[1][1].getText().equals(board[2][2].getText()) && !board[0][0].getText().equals("")) {
			for(int i=0;i<3;i++) {
				setWinner(board[i][i]);
			}
			gameOver = true;
			restart.setEnabled(true);
			return;
    	}
    	
    	//Anti-Diagonalt
    	if(board[0][2].getText().equals(board[1][1].getText()) && board[1][1].getText().equals(board[2][0].getText()) && !board[0][2].getText().equals("")) {
    		setWinner(board[0][2]);
    		setWinner(board[1][1]);
    		setWinner(board[2][0]);
    		gameOver = true;
    		restart.setEnabled(true);
    		return;
    	}
    	
    	//Oavgjort
    	if(turns==9) {
    		for(int r=0;r<3;r++) {
    			for(int k=0;k<3;k++) {
    				setTie(board[r][k]);	
    			}
    		}
    		gameOver = true;
    		restart.setEnabled(true);
    	}
    }
    
    void setWinner(JButton tile) {
    	tile.setForeground(Color.green);
    	tile.setBackground(Color.gray);
    	textLabel.setText(currentPlayer + " Won!");
    }
    
    void setTie (JButton tile) {
    	tile.setForeground(Color.orange);
    	tile.setBackground(Color.gray);
    	textLabel.setText("Draw!");
    }
}

