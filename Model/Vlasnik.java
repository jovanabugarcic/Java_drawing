package Model;

public class Vlasnik {
	private String ime;
	private String prezime;
	private Automobil auto;
	
	
	public String getIme() {
		return ime;
	}
	public void setIme(String ime) {
		this.ime = ime;
	}
	public String getPrezime() {
		return prezime;
	}
	public void setPrezime(String prezime) {
		this.prezime = prezime;
	}
	public Automobil getAuto() {
		return auto;
	}
	public void setAuto(Automobil auto) {
		this.auto = auto;
	}
	
	public Vlasnik(String ime, String prezime, Automobil Auto)
	{
		this.ime=ime;
		this.prezime=prezime;
		this.auto=Auto;
	}
	
	public boolean daLiJeVlasnik()
	{
		if(this.getIme().equals(auto.getImeVlasnika()) && this.getPrezime().equals(auto.getPrezimeVlasnika()))
		{
			return true;
		}
		return false;
	}
	public String toString()
	{
		String jeste="";
		
		boolean vlasnik=daLiJeVlasnik();
		if(vlasnik)
		{
			jeste="JEste";
		}else {
			jeste="Nije";
		}
		
		return "Ime: "+this.getIme()+" Prezime: "+this.getPrezime()+" Da li je vlasnik: "+ jeste;
	}
	

}
