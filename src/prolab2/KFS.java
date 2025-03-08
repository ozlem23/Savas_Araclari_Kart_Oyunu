/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prolab2;

/**
 *
 * @author ozlem
 */
public class KFS extends Kara {
	 public KFS(String kartAdi) {
	        super(0, 10, 10, "KFS", 20,"KFS");
	    }

	    @Override
	    public void DurumGuncelle(int hasar) {
	        setDayaniklilik(getDayaniklilik() - hasar);
	        System.out.println("KFS hasar aldı. Güncel dayanıklılık: " + getDayaniklilik());
	    }
            
            
            @Override
    public int hesaplaSaldiri(Savas_Araclari rakip) {
        return switch (rakip.getSinif()) {
            case "Deniz" -> getVurus() + 10;
            case "Hava" -> getVurus() + 20;
            default -> getVurus();
        };
	}

}