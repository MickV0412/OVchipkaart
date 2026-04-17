package ovchipkaart;

public class Paal {

	private double instapTarief = 3.50;
	Kaart helpKaart = new Kaart();

	public void inchecken(Kaart inchecken, locatie locatie) {
		if (inchecken.getisKaartGeldig() == false) {
			System.out.println("Kaart is niet meer geldig!");
			return;
		}

		if (inchecken.getSaldo() >= instapTarief) {
			System.out.println("Voldoende saldo");
		} else {
			System.out.println("Onvoldoende saldo");
		}
		if (inchecken.getisIngecheckt() == false) {
			inchecken.setIsIngecheckt(true);
			inchecken.setVertrekLocatie(locatie);
			System.out.println("Ingecheckt");
		} else {
			System.out.println("Je bent al ingecheckt.");
		}
	}

	public void uitchecken(Kaart kaart, locatie aankomst) {
		if (kaart.getisIngecheckt() == true) {
			kaart.setIsIngecheckt(false);
			double afstand = kaart.getVertrekLocatie().calculateDistance(aankomst);
			double kosten = instapTarief + (afstand * 0.20);
			kaart.saldoOphogen(-kosten);
			System.out.printf("Afstand: %.1f km%n", afstand);
			System.out.printf("Kosten: \u20ac%.2f%n", kosten);
			System.out.printf("Je bent uitgecheckt.");
		} else {
			System.out.println("Je bent niet ingecheckt.");
		}
	}

}