/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package minesweeper;
import java.awt.GridLayout;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JFrame;
import static javax.swing.JFrame.EXIT_ON_CLOSE;

/**
 *
 * @author DELL
 */
public class MSGUI {
    JFrame fr;
    JButton [][] buttons;
    String[][] arr=  new String[9][9];
    boolean[][] revealed = new boolean[9][9];
    BtnHandler hnd;
        
    public MSGUI()
    {
        initGUI();
    }
    private void initGUI()
    {
        buttons=new JButton[9][9];
               
        //Frame
        fr=new JFrame();
        fr.setLayout( new GridLayout(9,9));
        fr.setVisible(true);
        fr.setLocationRelativeTo(null);       
        fr.setDefaultCloseOperation(EXIT_ON_CLOSE);
        hnd=new BtnHandler(this);
        addButtons();
       
    }
    public void makeArr()
    {
        for(int i=0;i<9;i++)
        {
            for(int j=0;j<9;j++)
            {
                
                arr[i][j]=" ";
            }
        }
         Random rand=new Random();
        //Adding 10 mines
        int mines = 10;   
        int placed = 0;
        while(placed < mines)
        {
            int row = rand.nextInt(9);
            int col = rand.nextInt(9);

            if(!"✘".equals(arr[row][col]))
            {
                arr[row][col] = "✘";
                placed++;
            }
        }
        
        //Calc no of mines adjacent to square
        for(int i=0;i<9;i++)
        {
            for(int j=0;j<9;j++)
            {
                
                calcNum(i,j);
            }
        }
    }
    public void calcNum(int r,int c)
    {
        if("✘".equals(arr[r][c]))
        {
            return;
        }
                
        int count = 0;
        for(int i = r - 1; i <= r + 1; i++)
        {
            for(int j = c - 1; j <= c + 1; j++)
            {
                if(i >= 0 && i < 9 && j >= 0 && j < 9)
                {
                    if("✘".equals(arr[i][j]))
                    {
                        count++;
                    }
                }
            }
        }

    arr[r][c] = String.valueOf(count);
    }
    public void addButtons()
    {
        makeArr();
         for(int i=0;i<9;i++)
        {
             for(int j=0;j<9;j++)
             {
                 buttons[i][j]=new JButton(" ");
                // buttons[i][j].setC
                 final int row=i,col=j;
                 buttons[i][j].addActionListener(hnd);
                 fr.add(buttons[i][j]);
                 
             }
            
        }
    } 
}
