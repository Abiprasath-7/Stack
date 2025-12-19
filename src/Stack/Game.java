package Stack;

import java.util.Scanner;

class TicTacToe {
	Scanner sc = new Scanner(System.in);
	char[][] board = new char[3][3];
	char currentPlayer = 'X';
	 MyStack<char[][]> undoStack = new MyStack<>();
	 MyStack<char[][]> redoStack = new MyStack<>();
	 int attempt = 0;
	    
	TicTacToe() {
		initializeBoard();
	}

	public void displayBoard() {
		System.out.println(" \n=========== Board =========== \n");
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print(board[i][j]);
				if (j < 2)
					System.out.print(" | ");
			}
			System.out.println();
			if (i < 2)
				System.out.println("----------");
		}
		
	}
	
	char[][] copyBoard(char[][] src) {
	    char[][] copy = new char[3][3];
	    for (int i = 0; i < 3; i++) {
	        for (int j = 0; j < 3; j++) {
	            copy[i][j] = src[i][j];
	        }
	    }
	    
	    return copy;
	}
	

	void addUndo() {
		if(undoStack.isEmpty()) {
			System.out.println("No moves to undo!!");
			return;
		}
		
		try {
			for(int i=0;i<2;i++) {
				redoStack.push(copyBoard(board));
//				if(attempt <2) {
//					board = undoStack.pop();
//					attempt--;
//					break;
//				}
				board = undoStack.pop();
				attempt--;
			}
			
			
		} 
		catch (Exception e) {
			// TODO Auto-generated catch block
//			e.printStackTrace();
		}
		System.out.println("moves undo!");
//		currentPlayer = (currentPlayer == 'X')? 'O' : 'X';
		
	}
	void addRedo() throws Exception {
		if(redoStack.isEmpty()) {
			System.out.println("No moves to redo!!");
			return;
		}
		
		
		for(int i=0;i<2;i++) {
			undoStack.push(copyBoard(board));
//			if(attempt <2) {
//				board = redoStack.pop();
//				attempt++;
//				break;
//			}
			board = redoStack.pop();
			System.out.println("Loop breaks");
			attempt++;
		}
		
		
		System.out.println("moves Redo!");
//		currentPlayer = (currentPlayer == 'X')? 'O' : 'X';
		
	}
	void initializeBoard() {
		for (int i = 0; i < 3; i++)
			for (int j = 0; j < 3; j++)
				board[i][j] = ' ';
	}
	
	void move(int row , int column){
		
        undoStack.push(copyBoard(board));
        try {
			redoStack.clear();
		} catch (Exception e) {
			// TODO Auto-generated catch block
//			e.printStackTrace();
		}
        board[row][column] = currentPlayer;
//        System.out.println("values are pinting");
        
	}
	
	
	void printValueOnBoard() {
		try {
			while (true) {
				System.out.println("\nCurrent Player - " + currentPlayer);
				System.out.print("Enter the value of row(0 - undo , -1 redo ): ");
				int row = sc.nextInt() - 1;
				if (row == -1) {
					try {
						addUndo();
						displayBoard();
						continue;
					} catch (Exception e) {
						// TODO Auto-generated catch block
//						e.printStackTrace();
					}
				}
				if (row == -2) {
					try {
						addRedo();
						displayBoard();
						continue;
					} catch (Exception e) {
						// TODO Auto-generated catch block
//						e.printStackTrace();
					}
				}
				System.out.print("Enter the value of column: ");
				int column = sc.nextInt() - 1;
				sc.nextLine();

				if (board[row][column] != ' ') {
					System.out.println("already value there");
					continue;
				}
				if (row > 2 || row < 0 || column > 2 || column < 0) {
					System.out.println("Enter the correct Value");
				} 
				
				try {
					move(row,column);
				} catch (Exception e) {
					// TODO Auto-generated catch block
//					e.printStackTrace();
				}
				displayBoard();
				break;
			}
		}
		catch(ArrayIndexOutOfBoundsException e){
			System.out.println("Enter the correct value");
			currentPlayer = (currentPlayer == 'X')? 'O' : 'X';
			
		}
		

	}

	void startGame() {
		
		while (true) {
			
			// -------- print value ----------
			printValueOnBoard();
			attempt++;

			// -------- Winning Condition -----------
			if(attempt >= 5) {
				int empSpace = 0;
				if (winningCondition()) {
					System.out.println(" \n------------  " +currentPlayer + " Won the game ------------");
					break;
				}
				
				for(int i=0;i<3;i++) {
					for(int j=0;j<3;j++) {
						if(board[i][j] == ' ') {
							empSpace++;
						}
					}
				}
				if(empSpace ==0) {
					System.out.println("\n----------------- Match Draw -------------------");
				}
			}
			currentPlayer = (currentPlayer == 'X')? 'O' : 'X';
			
			
			

			// -------- Switching current Player -----------
//			if (currentPlayer == 'X') {
//				currentPlayer = 'O';
//			} else {
//				currentPlayer = 'X';
//			}
			
			
		}
		
	}

	public boolean winningCondition() {
//		System.out.println("\nCurrent Player: " + currentPlayer);

		if (board[0][0] == currentPlayer && board[0][1] == currentPlayer && board[0][2] == currentPlayer) {
			return true;
		}
		if (board[1][0] == currentPlayer && board[1][1] == currentPlayer && board[1][2] == currentPlayer) {
			return true;
		}
		if (board[2][0] == currentPlayer && board[2][1] == currentPlayer && board[2][2] == currentPlayer) {
			return true;
		}

		if (board[0][0] == currentPlayer && board[1][0] == currentPlayer && board[2][0] == currentPlayer) {
			return true;
		}
		if (board[0][1] == currentPlayer && board[1][1] == currentPlayer && board[2][1] == currentPlayer) {
			return true;
		}
		if (board[0][2] == currentPlayer && board[1][2] == currentPlayer && board[2][2] == currentPlayer) {
			return true;
		}
		if (board[0][0] == currentPlayer && board[1][1] == currentPlayer && board[2][2] == currentPlayer) {
			return true;
		}
		if (board[0][2] == currentPlayer && board[1][1] == currentPlayer && board[2][0] == currentPlayer) {
			return true;
		}
		
		
		return false;
	}
}

public class Game {

	public static void main(String[] args) {

		TicTacToe game = new TicTacToe();
		game.displayBoard();
		game.startGame();
	}

}
