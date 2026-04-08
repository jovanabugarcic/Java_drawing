package Model;

public final class Primer {
	private static int broj=0;
	private final int lopta;
	
	public final void metoda()
	{
		
	}
	public Primer()
	{
		lopta=19;
		broj++;
	}
	
	
	public void nesto1()
	{
		System.out.println("Uradio sam nesto drugo");
	}
	public static void nesto()
	{
		System.out.println("Uradio sam nesto");
	}
	
	@Override
	public String toString()
	{
		return "Broj primeraka klase je "+broj;
	}
}
