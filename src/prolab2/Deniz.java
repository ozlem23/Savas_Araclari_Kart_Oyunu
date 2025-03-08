/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prolab2;

/**
 *
 * @author ozlem
 */
public abstract class Deniz extends Savas_Araclari {
	 private int havaVurusAvantaji;

	    public Deniz(int seviyePuani, int dayaniklilik, int vurus, String altsinif, int havaVurusAvantaji,String kartAdi) {
	        super(seviyePuani, "Deniz", dayaniklilik, vurus, altsinif,kartAdi);}

    /**
     *
     * @param rakip
     * @return
     */
    @Override
	    public int hesaplaSaldiri(Savas_Araclari rakip) {
             return switch (rakip.getSinif()) {
                 case "Hava" -> getVurus() + 5;
                 case "Kara" -> getVurus() ;
                 default -> getVurus();
             };
           
	    }
	}