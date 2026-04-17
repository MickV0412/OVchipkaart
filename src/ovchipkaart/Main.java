package ovchipkaart;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		Kaart kaart = new Kaart();
		Paal paal = new Paal();
		locatie arnhem = new locatie("Arnhem", 0, 0);
		locatie nijmegen = new locatie("Nijmegen", 5, 18);
		Scanner scanner = new Scanner(System.in);
		boolean doorgaan = true;

		while (doorgaan) {
			System.out.println("Kies een optie: ");
			System.out.println("1. Inchecken ");
			System.out.println("2. Uitchecken ");
			System.out.println("3. Scan kaart ");
			System.out.println("4. Stoppen ");

			int keuze = Integer.parseInt(scanner.nextLine());

			switch (keuze) {
			case 1:
				System.out.println("Kies een locatie:");
				System.out.println("1. Arnhem");
				System.out.println("2. Nijmegen");
				int locatieKeuze = Integer.parseInt(scanner.nextLine());
				if (locatieKeuze == 1) {
					paal.inchecken(kaart, arnhem);
				} else {
					paal.inchecken(kaart, nijmegen);
				}
				break;
			case 2:
				System.out.println("Kies een locatie:");
				System.out.println("1. Arnhem");
				System.out.println("2. Nijmegen");
				int uitcheckLocatie = Integer.parseInt(scanner.nextLine());
				if (uitcheckLocatie == 1) {
					paal.uitchecken(kaart, arnhem);
				} else {
					paal.uitchecken(kaart, nijmegen);
				}
				break;
			case 3:
				boolean scanMenuAan = true;
				while (scanMenuAan) {
					System.out.println("Scankaart - Kies een optie:");
					System.out.println("1. Saldo ophogen");
					System.out.println("2. Saldo ophogen tot bedrag");
					System.out.println("3. Stoppen");

					int scanKeuze = Integer.parseInt(scanner.nextLine());

					switch (scanKeuze) {
					case 1:
						System.out.println("Hoeveel wilt u ophogen? ");
						double bedrag = Double.parseDouble(scanner.nextLine());
						double oudSaldo = kaart.getSaldo();
						kaart.saldoOphogen(bedrag);
						System.out.println("Oud saldo: " + oudSaldo);
						System.out.println("Nieuw saldo: " + kaart.getSaldo());
						break;

					case 2:
						System.out.println("Tot welk bedrag wilt u ophogen?");
						double doelBedrag = Double.parseDouble(scanner.nextLine());
						double oudSaldo2 = kaart.getSaldo();
						double opTeHogen = doelBedrag - kaart.getSaldo();
						kaart.saldoOphogen(opTeHogen);
						System.out.println("Oud salod: " + oudSaldo2);
						System.out.println("Nieuw saldo: " + doelBedrag);
						break;
					case 3:
						scanMenuAan = false;
						break;
					default:
						System.out.println("Ongeldige keuze.");
						break;
					}
				}
				break;
			case 4:
				doorgaan = false;
				break;
			default:
				System.out.println("Ongeldige keuze.");
				break;

			}
		}

	}

}
