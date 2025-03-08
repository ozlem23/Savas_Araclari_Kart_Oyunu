/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prolab2;

/**
 *
 * @author ozlem
 */
public class Firkateyn extends Deniz {
	public Firkateyn(String kartAdi) {
        super(0, 25, 10, "Fırkateyn", 5,"Firkateyn");
    }

    @Override
    public void DurumGuncelle(int hasar) {
        setDayaniklilik(getDayaniklilik() - hasar);
        System.out.println("Fırkateyn hasar aldı. Güncel dayanıklılık: " + getDayaniklilik());
    }
           @Override
    public int hesaplaSaldiri(Savas_Araclari rakip) {
        return switch (rakip.getSinif()) {
            case "Hava" -> getVurus() + 5;
            default -> getVurus();
        };
	}
}