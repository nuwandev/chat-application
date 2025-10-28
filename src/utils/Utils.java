/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import javax.swing.JButton;
import javax.swing.JTextField;

/**
 *
 * @author TN_Master
 */
public class Utils {
    public static void bindEnter(JTextField textField, JButton button) {
        textField.addActionListener(e -> button.doClick());
    }
}
