/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prolab2;

/**
 *
 * @author ozlem
 */
public class Obus extends Kara {
    public Obus(String kartAdi) {
        super(0, 20, 10, "Obus", 5,"Obus");
    }

    @Override
    public void DurumGuncelle(int hasar) {
        setDayaniklilik(getDayaniklilik() - hasar);
        System.out.println("Obüs hasar aldı. Güncel dayanıklılık: " + getDayaniklilik());
    }
           @Override
    public int hesaplaSaldiri(Savas_Araclari rakip) {
        return switch (rakip.getSinif()) {
            case "Deniz" -> getVurus() + 5;
            default -> getVurus();
        };
	}
}
