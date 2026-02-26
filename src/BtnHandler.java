/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package minesweeper;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JOptionPane;

/**
 *
 * @author DELL
 */
public class BtnHandler implements ActionListener{
    MSGUI ref;
    public BtnHandler(MSGUI obj)
    {
        ref=obj;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
         int r,c;
        JButton source=(JButton) e.getSource();
        for(int i=0;i<9;i++)
        {
            for(int j=0;j<9;j++)
            {
                if(source==ref.buttons[i][j])
                {
                    cellClicked(i,j);
                }
            }
        }
        
        
        
    }
    public void cellClicked(int row,int col)
    {
        if(ref.revealed[row][col]==true){return;}
        ref.revealed[row][col]=true;
        String value=ref.arr[row][col];
        if("✘".equals(value))
        {
            revealAll();
        }
        else if("0".equals(value))
        {
            ref.buttons[row][col].setText(value);
            revealNeighbours(row,col);
            
        }
        else
        {
            ref.buttons[row][col].setText(value);
        }
    }
    public void revealAll()
    {
        for(int i=0;i<9;i++)
        {
            for(int j=0;j<9;j++)
            {
                if("✘".equals(ref.arr[i][j]))
                {
                  ref.buttons[i][j].setText("✘"); 
                }
            }
        }
        
        JOptionPane.showMessageDialog(ref.fr, "GAME OVER!");
        System.exit(0);
        
    }
    public void revealNeighbours(int r,int c)
    {
        for(int i = -1; i <= 1; i++)
        {
            for(int j = -1; j <= 1; j++)
            {
                int newRow = r + i;
                int newCol = c + j;

                if(i == 0 && j == 0)
                    continue;
                 // Bounds check for 9x9
                if(newRow >= 0 && newRow < 9 && newCol >= 0 && newCol < 9)
                {
                // If not already revealed and not a mine
                    if(!ref.revealed[newRow][newCol] && !"✘".equals(ref.arr[newRow][newCol]))
                    {
                        cellClicked(newRow, newCol);
                    }
                }
            }
        }
    }
}