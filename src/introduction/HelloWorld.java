package src.introduction;

import Model.Automobil;
import Model.Osoba;
import Model.Polje;
import Model.Primer;
import Model.Radnik;
import Model.Sef;
import Model.Student;
import geometry.Ajkula;
import geometry.Circle;
import geometry.Donut;
import geometry.Gepard;
import geometry.Line;
import geometry.Point;
import geometry.Shape;
import geometry.Moveable;
import geometry.Patka;
import geometry.Trcanje;
import geometry.Plivanje;
import geometry.Letenje;
public class HelloWorld {

	public static void main(String[] args) {
		/*
		Student s=new Student();
		System.out.println("Random");
		Automobil ferari=new Automobil();
		ferari.setModel("9/11");
		System.out.println(ferari.getModel());
		System.out.println("<"+s.getIme()+">");
		s.setIme("Marko");
		System.out.println("<"+s.getIme()+">");
		
		
		Student s1=new Student(s);
		System.out.println("<"+s1.getIme()+">");
		
		Point tacka=new Point();
		tacka.setX(5);
		System.out.println(tacka.getY());
		double x=22.99;
		double y=998.8;
		boolean probaSelected=true;
		Point tacka2=new Point( x,  y);
		System.out.println(tacka2.getX());
		
		Point point1=new Point();
		Point point2=new Point();
		Line line1=new Line();
		point1.setX(5);
		point2.setY(3);
		point1.setY(10.2);
		point2.setX(2);
		point1.setX(point2.getY());
		
		
		line1.getEndPoint();
		line1.getStartPoint();
		
		line1.setStartPoint(point1);
		line1.setEndPoint(point2);
		System.out.println("Pocetna tacka je "+ line1.getStartPoint().getX() +" "+ line1.getStartPoint().getY());
		System.out.println("Krajnja tacka je "+ line1.getEndPoint().getX() +" "+ line1.getEndPoint().getY());
		
		line1.getEndPoint().setY(23);
		System.out.println("Y koordinata krajnje tacke je sada "+ line1.getEndPoint().getY());
		System.out.println("A Y koordinata pocetne je i dalje "+line1.getStartPoint().getY());
		
		line1.getStartPoint().setX(line1.getEndPoint().getY());
		System.out.println("X koordinata pocetne je sad "+ line1.getStartPoint().getX());
		System.out.println(tacka2.distance(11.22, 10.6));
		
		
		
		Circle c=new Circle();
		c.setCenter(new Point(9,8));
		System.out.println(c.getRadius());
		c.setRadius(5);
		
		Point p1=new Point(5,6);
		Point p2=new Point(3,2);
		
		line1.setStartPoint(p2);
		line1.setEndPoint(p1);
		Point startPoint=line1.getStartPoint();
		double distance=line1.getEndPoint().distance(startPoint.getX(), startPoint.getY());
		System.out.println(distance);
		double newValue=distance+c.getRadius();
		
		c.getCenter().setX(newValue);
		
		System.out.println(c.getCenter().getX());
		
		
		c.print();
		System.out.println(c);
		
		
		Circle c1=new Circle();
		Circle c2=new Circle();
		
		
		if(c1.equals(c2))
		{
			System.out.println("Dva kruga su ista");
		}else {
			System.out.println("Dva kruga nisu ista");
		}
		
		Circle circle1=new Circle();
		line1.getEndPoint().setX((int)(line1.length() - 
				(line1.getStartPoint().getX() 
						+ line1.getStartPoint().getY())));
		
		
		System.out.println(line1);
		
		
		
		
		
		//Napraviti klasu Automobil, od polja je potrebno da ima marku, model, godiste, kubikazu i ime i prezime vlasnika
		//napraviti metode pristupa get/set
		//napraviti prazan konsturktor,konstruktor sa parametrima koji prima marku model a ostale vrednosti postavlja na podrazumevane
		//napraviti kostruktor sa svim parametrima parametrima koji ce koristiti vec postojeci za ono sto moze
		//ono sto ne pokriva postojeci konstruktor dodeliti u ovom
		//napisati toString metodu i equals
		
		//Napraviti Klasu Vlasnik koja ima ima, prezime, i AUTOMOBIL
		//napisati motode pristupa i konstruktor sa svim parametrima
		//Napiati metodu daLiJeVlasnik() ova metoda treba da proveri da li se ime i prezime vlasnika poklapa sa
		//imenom i prezimenom vlasnika iz automobila
		
		
		//napisati toString metodu koja ce ispisati sva polja i dodatno ispisuje da li je VLasnik zaista vlasnik automobila
		
		
		*/
		
		
		/*
		Shape s=new Point();
		Circle c=new Donut();
		if(d instanceof Shape && !(d instanceof Circle) )
		{
			
		}
		*/
		
		Point p=new Point();
		
		Polje p1=new Polje();
		p1.print();
		
		
		Polje p2=new Polje();
		p1.print();
		p2.print();
		
		Point p3;
		Radnik rade=new Radnik();
		Sef slobo=new Sef();
		
		if(slobo instanceof Sef && slobo instanceof Osoba)
		{
			
		}
		if(rade instanceof Radnik && rade instanceof Osoba)
		{
			
		}
		Osoba milan=new Radnik();
		Osoba marko=new Sef();
		
		milan.print();
		marko.print();
		rade.print();
		slobo.print();
		Moveable m=new Point();
		Trcanje gepard=new Gepard();
		Plivanje ajkula=new Ajkula();
		Letenje patka=new Patka();
		Plivanje pp=new Patka();
		Trcanje tt=new Patka();
		radnicka(rade);
		
		

		int x;
	}

	public static float podeli(int b1, int b2)
	{
		return (float)b1/b2;
	}
	public static void provera(Plivanje p, Letenje l)
	{
		if(p.equals(l))
		{
			System.out.println("Isti su");
		}
	}
	public static void ispis(Patka p)
	{
		p.trcanje();
		p.letenje();
		p.plivanje();
	}
	public static void radnicka(Radnik r)
	{
		r.toString();
	}
}
