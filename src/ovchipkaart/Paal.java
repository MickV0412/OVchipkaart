package ovchipkaart;

public class Paal {

	private boolean inchecken;
	private double instapTarief = 3.50;
	private boolean uitchecken;
	Kaart helpKaart = new Kaart();

	public void inchecken(Kaart inchecken) {
		System.out.println(helpKaart.getisKaartGeldig());
			if (inchecken.getSaldo() >= instapTarief) {
				System.out.println("Voldoende saldo");
			} else {
				System.out.println("Onvoldoende saldo");
			}
		if (inchecken.getisIngecheckt() == false) {
			System.out.println("Ingecheckt");
		} else {
			System.out.println("Je bent al ingecheckt.");
		}
	
	
	}
}