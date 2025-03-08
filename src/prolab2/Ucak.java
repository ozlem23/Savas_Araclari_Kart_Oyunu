/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prolab2;

/**
 *
 * @author ozlem
 */
public class Ucak extends Hava {
    public Ucak(String kartAdi) {
        super(0,20, 10, "Ucak", 10,"Ucak");
    }

    @Override
    public void DurumGuncelle(int hasar) {
        setDayaniklilik(getDayaniklilik() - hasar);
        System.out.println("Uçak hasar aldı. Güncel dayanıklılık: " + getDayaniklilik());
    }
           @Override
    public int hesaplaSaldiri(Savas_Araclari rakip) {
        return switch (rakip.getSinif()) {
            case "Kara" -> getVurus() +10;
            default -> getVurus();
        };
	}
}
