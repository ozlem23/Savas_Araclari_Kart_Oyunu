/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prolab2;

/**
 *
 * @author ozlem
 */

public abstract class Savas_Araclari {
    private int seviyePuani;
    private String sinif;
    private String altsinif;
    private int dayaniklilik;
    private int vurus;
    public String kartAdi;
    String getKartAdi;
    // Konstrüktör
    public Savas_Araclari(int seviyePuani, String sinif, int dayaniklilik, int vurus, String altsinif,String kartAdi) {
        this.seviyePuani = seviyePuani;
        this.sinif = sinif;
        this.altsinif = altsinif;
        this.dayaniklilik = dayaniklilik;
        this.vurus = vurus;
        this.kartAdi = kartAdi;
    }

    // Getter ve Setter Metodlar
    public int getSeviyePuani() {
        return seviyePuani;
    }

    public void setSeviyePuani(int seviyePuani) {
        this.seviyePuani = seviyePuani;
    }
    public String getKartAdi() {
        return kartAdi;
    }

    public void setKartAdi(String kartAdi) {
        this.kartAdi = kartAdi;
    }
    public String getSinif() {
        return sinif;
    }

    public void setSinif(String sinif) {
        this.sinif = sinif;
    }

    public String getAltsinif() {
        return altsinif;
    }

    public void setAltsinif(String altsinif) {
        this.altsinif = altsinif;
    }

    public int getDayaniklilik() {
        return dayaniklilik;
    }

    public void setDayaniklilik(int dayaniklilik) {
        this.dayaniklilik = dayaniklilik;
    }

    public int getVurus() {
        return vurus;
    }

    public void setVurus(int vurus) {
        this.vurus = vurus;
    }

    // Abstract Metodlar
    public abstract void DurumGuncelle(int hasar);

    // Kart Puanı Gösterim Metodu
    public void KartPuaniGoster() {
        System.out.println("Sınıf: " + sinif);
        System.out.println("Dayanıklılık: " + dayaniklilik);
        System.out.println("Seviye Puanı: " + seviyePuani);
        System.out.println("Vuruş Gücü: " + vurus);
    }
   
public abstract int hesaplaSaldiri(Savas_Araclari rakip);
// Her kartın saldırı sonucunda dayanıklılık değişimini hesaplar
public void saldir(Savas_Araclari rakip) {
    int saldiriDegeri = hesaplaSaldiri(rakip);
    int kalanDayaniklik = rakip.getDayaniklilik() - saldiriDegeri;

    // Kart elendiğinde seviye puanı ekle
    if (kalanDayaniklik <= 0) {
        rakip.setDayaniklilik(0);
        rakip.setSeviyePuani(Math.max(10, rakip.getSeviyePuani()));  // Seviye puanı artışı
    } else {
        rakip.setDayaniklilik(kalanDayaniklik);
    }
}

}