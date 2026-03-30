package ovchipkaart;

public class Paal {

	private boolean inchecken;
	private double instapTarief = 3.50;
	Kaart helpKaart = new Kaart();

	public void inchecken(Kaart inchecken) {
		System.out.println(helpKaart.getisKaartGeldig());
		
			if (inchecken.getSaldo() >= instapTarief) {
				System.out.println("Voldoende saldo");	
			} else {
				System.out.println("Onvoldoende saldo");
			}
		if (inchecken.getisIngecheckt() == false) {
			inchecken.setIsIngecheckt(true);
			System.out.println("Ingecheckt");
		} else {
			System.out.println("Je bent al ingecheckt.");
		}
	}
	public void uitchecken(Kaart kaart) {
	    if (kaart.getisIngecheckt() == true ) {
	    	kaart.setIsIngecheckt(false);
	    	kaart.setSaldo(kaart.getSaldo() - instapTarief);
	    	System.out.println("Je bent uitgecheckt.");
	    } else {
	        System.out.println("Je bent niet ingecheckt.");
	    }
	}

	
}