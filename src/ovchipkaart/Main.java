package ovchipkaart;

public class Main {

	public static void main(String[] args) {

	Kaart kaart = new Kaart();
	Paal paal = new Paal();
	
	paal.inchecken(kaart);
	paal.uitchecken(kaart);
	
	}
	
}
