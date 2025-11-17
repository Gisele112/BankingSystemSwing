/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;

import java.awt.Frame;
import javax.swing.JFrame;
import javax.swing.JTextArea;

/**
 *
 * @author User
 */
public class testSwing {
    public static void main(String[] args) {
        JFrame testFrame = new JFrame();
        testFrame.setTitle("JAVA THURSDAY Class");
//        testFrame.show();
       testFrame.setSize(700, 800);
       testFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       
       JTextArea comment = new JTextArea();
       testFrame.add(comment);
       testFrame.setVisible(true);
    }
}
