/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prolab2;

/**
 *
 * @author ozlem
 */

import java.util.ArrayList;
//import java.util.Random;

public class Oyuncu {    private int oyuncuID;
    private String oyuncuAdi;
    int skor;
   public ArrayList<Savas_Araclari> kartListesi;

    // Parametresiz Yapıcı
    
    public Oyuncu() {
        this.oyuncuID = 0;
        this.oyuncuAdi = null;
        this.skor = 0;
        this.kartListesi = new ArrayList<>();
    }

    // Parametreli Yapıcı
    public Oyuncu(int oyuncuID, String oyuncuAdi, int skor) {
        this.oyuncuID = oyuncuID;
        this.oyuncuAdi = oyuncuAdi;
        this.skor = skor;
        this.kartListesi = new ArrayList<>();
    }

    // Skor gösterme fonksiyonu
    public void SkorGoster() {
        System.out.println(oyuncuAdi + " Skor: " + skor);
    }

  
        
    

    // Kart ekleme fonksiyonu
    public void kartEkle(Savas_Araclari kart) {
        kartListesi.add(kart);
    }

    // Getter ve Setter metotları
    public int getOyuncuID() {
        return oyuncuID;
    }

    public void setOyuncuID(int oyuncuID) {
        this.oyuncuID = oyuncuID;
    }

    public String getOyuncuAdi() {
        return oyuncuAdi;
    }

    public void setOyuncuAdi(String oyuncuAdi) {
        this.oyuncuAdi = oyuncuAdi;
    }

    public int getSkor() {
        return skor;
    }

    public void setSkor(int skor) {
        this.skor = skor;
    }

    public ArrayList<Savas_Araclari> getKartListesi() {
        return kartListesi;
    }

    public void setKartListesi(ArrayList<Savas_Araclari> kartListesi) {
        this.kartListesi = kartListesi;
    }
    
    
}
