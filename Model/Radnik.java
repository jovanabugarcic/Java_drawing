package Model;

public class Radnik extends Osoba {
	private int plata;
	
	public Radnik()
	{
		
	}
	public void print()
	{
		System.out.println("Ja sam radnik");
	}
	public void nesto()
	{
		
	}
	@Override
	public String toString() {
		return "Radnikova plata=" + plata + ", ime=" + name + ", prezime=" + prezime;
	}
	
}
