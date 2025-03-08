/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prolab2;

/**
 *
 * @author ozlem
 */
public abstract class Hava extends Savas_Araclari {
	 private int karaVurusAvantaji;

	  public Hava(int seviyePuani, int dayaniklilik, int vurus, String altsinif, int havaVurusAvantaji,String kartAdi) {
	        super(seviyePuani, "Hava", dayaniklilik, vurus, altsinif,kartAdi);}

	    public int getKaraVurusAvantaji() {
	        return karaVurusAvantaji;
	    }
	    
    /**
     *
     * @param rakip
     * @return
     */
    @Override
	    public int hesaplaSaldiri(Savas_Araclari rakip) {
             return switch (rakip.getSinif()) {
                 case "Kara" -> getVurus() + 5;
                 case "Deniz" -> getVurus() ;
                 default -> getVurus();
             }; // Kara araçlarına karşı avantaj
             // Deniz araçlarına karşı zayıflama
             // Hava araçları birbirine eşit
	    }
	}
