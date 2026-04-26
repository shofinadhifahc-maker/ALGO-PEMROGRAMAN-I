import javax.swing.JOptionPane;/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class Latihan2 {
    public static void main( String[] args) {
        String nama = "";
        
        nama = JOptionPane.showInputDialog("Ketik nama anda : ");
        String msg = "Hello " + nama +"\nLanjutkan belajarnya pasti menjadi programmer java !";
        JOptionPane.showMessageDialog(null, msg);
    }
}
