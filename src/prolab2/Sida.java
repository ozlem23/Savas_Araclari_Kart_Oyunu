/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prolab2;

/**
 *
 * @author ozlem
 */


public class Sida extends Deniz {
    public Sida(String kartAdi) {
        super(0, 15, 10, "Sida", 10,"Sida");
    }
//int seviyePuani, String sinif, int dayaniklilik, int vurus, String altsinif
    @Override
    public void DurumGuncelle(int hasar) {
        setDayaniklilik(getDayaniklilik() - hasar);
        System.out.println("SİDA hasar aldı. Güncel dayanıklılık: " + getDayaniklilik());
    }
    
            @Override
    public int hesaplaSaldiri(Savas_Araclari rakip) {
        return switch (rakip.getSinif()) {
            case "Kara" -> getVurus() + 10;
            case "Hava" -> getVurus() + 10;
            default -> getVurus();
        };
	}
}
