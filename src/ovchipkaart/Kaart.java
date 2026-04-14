package ovchipkaart;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Kaart {

	private double saldo = 4.00;
	private int kaartNummer;
	private boolean isIngecheckt = false;
	private LocalDate datum = LocalDate.now(); 
	private DateTimeFormatter vervaltOp = DateTimeFormatter.ofPattern("08-08-2030");
	
	public String getisKaartGeldig() {
		String geldigTot = datum.format(vervaltOp);
		return geldigTot;
	}
	
	public double getSaldo() {
		return saldo;
	}
	public boolean getisIngecheckt() {
		return isIngecheckt;
	}
	public void setIsIngecheckt(boolean ingecheckt) {
	    this.isIngecheckt = ingecheckt;
	}
	public void saldoOphogen(double bedrag) {
	    saldo += bedrag;
	}
	private locatie vertrekLocatie;
	
	public locatie getVertrekLocatie() {
		return vertrekLocatie;
	}
	public void setVertrekLocatie(locatie nieuweLocatie) {
		this.vertrekLocatie = nieuweLocatie;
	}
}
