/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugasrian;

/**
 *
 * @author nfali
 */
public class WaktuTempuh {
    public static void main(String[] args) {
        double jarakBulan = 384400; // km
        double jarakMatahari = 152100000; // km
        double kecepatanCahaya = 300000; // km/s

        double waktuBulan = jarakBulan / kecepatanCahaya;
        double waktuMatahari = jarakMatahari / kecepatanCahaya;

        System.out.println("Waktu tempuh ke bulan = " + waktuBulan + " detik");
        System.out.println("Waktu tempuh ke matahari = " + waktuMatahari + " detik");
    }
}
