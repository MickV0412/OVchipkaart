package ovchipkaart;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		Kaart kaart = new Kaart();
		Paal paal = new Paal();
		locatie arnhem = new locatie ("Arnhem", 0, 0);
		locatie nijmegen = new locatie ("Nijmegen", 5, 18);
		Scanner scanner = new Scanner(System.in);
		boolean doorgaan = true;

		while (doorgaan) {
			System.out.println("Kies een optie: ");
			System.out.println("1. Inchecken ");
			System.out.println("2. Uitchecken ");
			System.out.println("3. Saldo ophogen ");
			System.out.println("4. Saldo ophogen tot bedrag: ");
			System.out.println("5. Stoppen ");

			int keuze = Integer.parseInt(scanner.nextLine());

			switch (keuze) {
			case 1:
				System.out.println("Kies een locatie:");
				System.out.println("1. Arnhem");
				System.out.println("2. Nijmegen");
				int locatieKeuze = Integer.parseInt(scanner.nextLine());
				if(locatieKeuze == 1) {
					paal.inchecken(kaart, arnhem);
				}else {
					paal.inchecken(kaart, nijmegen);
				}
				break;
			case 2:
				System.out.println("Kies een locatie:");
				System.out.println("1. Arnhem");
				System.out.println("2. Nijmegen");
				int uitcheckLocatie = Integer.parseInt(scanner.nextLine());
				if(uitcheckLocatie == 1) {
					paal.uitchecken(kaart, arnhem);
				}else {
					paal.uitchecken(kaart, nijmegen);
				}
				break;
			case 3:
				System.out.println("Hoeveel wilt u ophogen? ");
				double bedrag = Double.parseDouble(scanner.nextLine());
				double oudSaldo = kaart.getSaldo();
				kaart.saldoOphogen(bedrag);
				System.out.println("Oud saldo: " + oudSaldo);
				System.out.println("Nieuw saldo: " + kaart.getSaldo());
				break;
			case 4:
				System.out.println("Tot welk bedrag wilt u ophogen?");
				double doelbedrag = Double.parseDouble(scanner.nextLine());
				double oudSaldo4 = kaart.getSaldo();
				double opTeHogen = doelbedrag - kaart.getSaldo();
				kaart.saldoOphogen(opTeHogen);
				System.out.println("Oud saldo: " + oudSaldo4);
				System.out.println("Nieuw saldo: " + doelbedrag);
				break;
			case 5:
				doorgaan = false;
				break;
			default:
				System.out.println("Ongeldige keuze.");
				break;

			}
		}

	}

}
