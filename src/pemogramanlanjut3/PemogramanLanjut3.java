/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pemogramanlanjut3;
import javax.swing.JOptionPane;
/**
 *
 * @author macbookprom12020
 */
public class PemogramanLanjut3 {

    /**
     * @param args the command line arguments
     */
    public static double luasPersegiPanjang(double panjang, double lebar) {
        return panjang * lebar;
        }

    public static double luasSegitiga(double alas, double tinggi) {
        return 0.5 * alas * tinggi;
        }

    public static double luasLingkaran(double jariJari) {
        return Math.PI * Math.pow(jariJari, 2);
         }

    public static void main(String[] args) {
        String pStr = JOptionPane.showInputDialog("Masukkan Panjang Persegi Panjang:");
        String lStr = JOptionPane.showInputDialog("Masukkan Lebar Persegi Panjang:");
        double p = Double.parseDouble(pStr);
        double l = Double.parseDouble(lStr);
        double hasilPP = luasPersegiPanjang(p, l);
        
        String aStr = JOptionPane.showInputDialog("Masukkan Alas Segitiga:");
        String tStr = JOptionPane.showInputDialog("Masukkan Tinggi Segitiga:");
        double a = Double.parseDouble(aStr);
        double t = Double.parseDouble(tStr);
        double hasilSgt = luasSegitiga(a, t);
        
        String rStr = JOptionPane.showInputDialog("Masukkan Jari-jari Lingkaran:");
        double r = Double.parseDouble(rStr);
        double hasilLkr = luasLingkaran(r);
        
        String pesan = String.format(
            "Hasil Perhitungan Luas:\n" +
            "1. Persegi Panjang: %.1f\n" +
            "2. Segitiga: %.1f\n" +
            "3. Lingkaran: %.2f", 
            hasilPP, hasilSgt, hasilLkr );
        
        JOptionPane.showMessageDialog(null, pesan);
        
        System.exit(0);
        
        
    }
    
}
