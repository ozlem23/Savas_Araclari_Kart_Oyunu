/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prolab2;

/**
 *
 * @author ozlem
 */
public abstract class Kara extends Savas_Araclari {
    private int denizVurusAvantaji;
public Kara(int seviyePuani, int dayaniklilik, int vurus, String altsinif, int havaVurusAvantaji,String kartAdi) {
	        super(seviyePuani, "Kara", dayaniklilik, vurus, altsinif,kartAdi);}

    public int getDenizVurusAvantaji() {
        return denizVurusAvantaji;
    }

    public void setDenizVurusAvantaji(int denizVurusAvantaji) {
        this.denizVurusAvantaji = denizVurusAvantaji;
    }
    @Override
    public int hesaplaSaldiri(Savas_Araclari rakip) {
        return switch (rakip.getSinif()) {
            case "Deniz" -> getVurus() + 5;
            case "Hava" -> getVurus();
            default -> getVurus();
        }; // Deniz araçlarına karşı avantaj
        // Hava araçlarına karşı zayıflama
        // Kara araçları birbirine eşit
    }
}
