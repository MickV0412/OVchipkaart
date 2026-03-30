package ovchipkaart;
import java.util.Scanner;

public class Servicepunt {
    private double saldo = 4.00;
    private int saldoOpwaarderen;
    private int saldoBekijken;

    public static void main(String[] args) {
        Kaart mijnKaart = new Kaart();
        Scanner geldToevoegen = new Scanner(System.in);
        System.out.println("Hoeveel geld wilt u toevoegen? ");
        double nieuweSaldo = Double.parseDouble(geldToevoegen.nextLine());

        if (nieuweSaldo > 0) {
            mijnKaart.saldoOphogen(nieuweSaldo);
            System.out.println("Nieuw saldo is: " + mijnKaart.getSaldo());
        }
    }
}