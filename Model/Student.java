package Model;

public class Student {

	//polja atributi
	private String Ime;
	private String Prezime;
	private int Godine;
	
	//konstruktori sluze za pravljenje objekta
	
	//prazan - koristi se za defaultne vrednosti
	public Student()
	{
		Ime="";
		Prezime="";
		Godine=0;
	}
	
	
	//sa parametrima - kada znam kakav objekat hocu da napravim
	public Student(String Ime,String Prezime,int godine)
	{
		this.Ime=Ime;
		this.Prezime=Prezime;
		Godine=godine;
	}
	
	
	//konstruktor kopije - sluzi za kopiranje objekta
	public Student(Student s) {
		
		//this(s.getIme(),s.getPrezime(),s.getGodine());
		Ime=s.Ime;
		Prezime=s.Prezime;
		Godine=s.Godine;
	}
	
	
	
	
	
	//getteri i setteri, getteri sluzi da dobijemo vrednost setteri sluze da promenimo vrednost
	
	public String getIme()
	{
		return Ime;
	}
	
	public void setIme(String ime)
	{
		if(ime.equals("Petar"))
		{
			return;
		}
		Ime=ime;
	}


	public String getPrezime() {
		return Prezime;
	}


	public void setPrezime(String prezime) {
		Prezime = prezime;
	}


	public int getGodine() {
		return Godine;
	}


	public void setGodine(int godine) {
		Godine = godine;
	}
	
	
}
