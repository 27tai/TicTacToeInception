import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class App 
{
    public static void main(String[] args) throws Exception 
    {
        new TicTacToeInception();
    }
}

class TicTacToeInception {
    int boardWidth = 600;
    int boardHeight = 650; //50px for the text panel on top

    JFrame frame = new JFrame("Tic-Tac-Toe-Inception");
    JLabel textLabel = new JLabel();
    JPanel textPanel = new JPanel();
    JPanel boardPanel = new JPanel();

    JButton[][] board = new JButton[9][9];
    String playerX = "X";
    String playerO = "O";
    String progress[][]= new String[3][3];
    String currentPlayer = playerX;

    boolean gameOver = false;
    int wins = 0;

    TicTacToeInception() {
        frame.setVisible(true);
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        textLabel.setBackground(Color.darkGray);
        textLabel.setForeground(Color.white);
        textLabel.setFont(new Font("Arial", Font.BOLD, 50));
        textLabel.setHorizontalAlignment(JLabel.CENTER);
        textLabel.setText("X's Turn");
        textLabel.setOpaque(true);

        textPanel.setLayout(new BorderLayout());
        textPanel.add(textLabel);
        frame.add(textPanel, BorderLayout.NORTH);

        boardPanel.setLayout(new GridLayout(9, 9));
        boardPanel.setBackground(Color.darkGray);
        frame.add(boardPanel);

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                JButton tile = new JButton();
                board[r][c] = tile;
                boardPanel.add(tile);

                tile.setBackground(Color.darkGray);
                tile.setForeground(Color.white);
                tile.setFont(new Font("Arial", Font.BOLD, 40));
                tile.setFocusable(false);
                tile.setText("_");

                tile.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        if (gameOver) return;
                        JButton tile = (JButton) e.getSource();
                        if (tile.getText() == "_") 
                        {
                            Point p=tile.getLocation();
                            tile.setText(currentPlayer);
                            checkBlockWinner(p.x/65,(p.y-2)/61);
                            checkWinner();
                            if (!gameOver) 
                            {
                                nextRound(p.x/65,(p.y-2)/61);
                                currentPlayer = currentPlayer == playerX ? playerO : playerX;
                                textLabel.setText(currentPlayer + "'s Turn");
                            }
                        }

                    }
                });
            }
        }
    }

    void nextRound(int x,int y)
    {
        int t=0;
        if(progress[x%3][y%3]==null)
        {
            for(int r=0;r<9;r++)
            {
                for(int c=0;c<9;c++)
                {
                    if(c>=3*(x%3)&&c<3*(1+x%3)&&r>=3*(y%3)&&r<3*(1+y%3))
                    {
                        board[r][c].setBackground(Color.green);
                        if(board[r][c].getText()==""||board[r][c].getText()=="_")
                        {
                            board[r][c].setText("_");
                            t++;
                        }
                    }
                    else
                    {
                        board[r][c].setBackground(Color.darkGray);
                        if(board[r][c].getText()=="_")
                        {
                            board[r][c].setText("");
                        }
                    }
                }
            }
            if(t==0)
            {
                progress[x%3][y%3]="T";
                wins++;
            }
        }
        if(progress[x%3][y%3]!=null)
        {
            for(int r=0;r<9;r++)
            {
                for(int c=0;c<9;c++)
                {
                    board[r][c].setBackground(Color.darkGray);
                    if(board[r][c].getText()=="")
                    {
                        board[r][c].setText("_");
                    }
                }
            }
        }
    }
    
    void checkBlockWinner(int x,int y) 
    {
        if(x<3) x=0;
        else if(x>5) x=2;
        else x=1;
        if(y<3) y=0;
        else if(y>5) y=2;
        else y=1;
        //horizontal
        for (int r = y*3; r < (y+1)*3; r++) 
        {
            if (board[r][x*3].getText() == "_") continue;

            if (board[r][x*3].getText() == board[r][x*3+1].getText() &&
                board[r][x*3+1].getText() == board[r][x*3+2].getText()) 
            {
                for (int i = y*3; i < (y+1)*3; i++) 
                {
                    for(int j=x*3;j<(x+1)*3;j++)
                    {
                        board[i][j].setText(currentPlayer);
                    }
                }
                progress[x][y]=currentPlayer;
                wins++;
                return;
            }
        }

        //vertical
        for (int c = x*3; c < (x+1)*3; c++) 
        {
            if (board[y*3][c].getText() == "_") continue;
            
            if (board[y*3][c].getText() == board[y*3+1][c].getText() &&
                board[y*3+1][c].getText() == board[y*3+2][c].getText()) 
            {
                    for (int i = y*3; i < (y+1)*3; i++) 
                    {
                        for(int j=x*3;j<(x+1)*3;j++)
                        {
                            board[i][j].setText(currentPlayer);
                        }
                    }
                    progress[x][y]=currentPlayer;
                    wins++;
                return;
            }
        }

        //diagonally
        if (board[y*3][x*3].getText() == board[y*3+1][x*3+1].getText() &&
            board[y*3+1][x*3+1].getText() == board[y*3+2][x*3+2].getText() &&
            board[y*3][x*3].getText() != "_") 
        {
                for (int i = y*3; i < (y+1)*3; i++) 
                {
                    for(int j=x*3;j<(x+1)*3;j++)
                    {
                        board[i][j].setText(currentPlayer);
                    }
                }
                progress[x][y]=currentPlayer;
                wins++;
            return;
        }

        //anti-diagonally
        if (board[y*3][x*3+2].getText() == board[y*3+1][x*3+1].getText() &&
            board[y*3+1][x*3+1].getText() == board[y*3+2][x*3].getText() &&
            board[y*3][x*3+2].getText() != "_") 
        {
                for (int i = y*3; i < (y+1)*3; i++) 
                {
                    for(int j=x*3;j<(x+1)*3;j++)
                    {
                        board[i][j].setText(currentPlayer);
                    }
                }
                progress[x][y]=currentPlayer;
                wins++;
            return;
        }
    }

    void checkWinner() 
    {
        //horizontal
        for (int r = 0; r < 3; r++) {
            if (progress[r][0] == null) continue;

            if (progress[r][0] == progress[r][1] &&
                progress[r][1] == progress[r][2]) {
                textLabel.setText(currentPlayer + " is the winner!");
                gameOver = true;
                return;
            }
        }

        //vertical
        for (int c = 0; c < 3; c++) {
            if (progress[0][c] == null) continue;
            
            if (progress[0][c] == progress[1][c] &&
                progress[1][c] == progress[2][c]) {
                textLabel.setText(currentPlayer + " is the winner!");
                gameOver = true;
                return;
            }
        }

        //diagonally
        if (progress[0][0] == progress[1][1] &&
            progress[1][1] == progress[2][2] &&
            progress[0][0] != null) {
            textLabel.setText(currentPlayer + " is the winner!");
            gameOver = true;
            return;
        }

        //anti-diagonally
        if (progress[0][2] == progress[1][1] &&
            progress[1][1] == progress[2][0] &&
            progress[0][2] != null) {
            textLabel.setText(currentPlayer + " is the winner!");
            gameOver = true;
            return;
        }

        //tie
        if (wins == 9) 
        {
            textLabel.setText("Tie!");
            gameOver = true;
            return;
        }
    }
}
