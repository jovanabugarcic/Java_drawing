package Model;

public class Polje {
	
	public static int broj=0;
	
	public Polje()
	{
		broj++;
	}
	
	public void print()
	{
		System.out.println("Broj primeraka je "+broj);
	}
}
