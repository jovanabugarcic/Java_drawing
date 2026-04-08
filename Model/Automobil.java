package Model;

import java.util.Objects;

public class Automobil {
	private String marka;
	private String model;
	private int godiste;
	private int kubikaza;
	private String imeVlasnika;
	private String prezimeVlasnika;
	
	public Automobil()
	{
		
	}
	
	public String getMarka() {
		return marka;
	}

	public void setMarka(String marka) {
		this.marka = marka;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public int getGodiste() {
		return godiste;
	}

	public void setGodiste(int godiste) {
		this.godiste = godiste;
	}

	public int getKubikaza() {
		return kubikaza;
	}

	public void setKubikaza(int kubikaza) {
		this.kubikaza = kubikaza;
	}

	public String getImeVlasnika() {
		return imeVlasnika;
	}

	public void setImeVlasnika(String imeVlasnika) {
		this.imeVlasnika = imeVlasnika;
	}

	public String getPrezimeVlasnika() {
		return prezimeVlasnika;
	}

	public void setPrezimeVlasnika(String prezimeVlasnika) {
		this.prezimeVlasnika = prezimeVlasnika;
	}

	public Automobil(String marka, String Model)
	{
		this.marka=marka;
		this.model=Model;
		this.godiste=0;
		this.kubikaza=0;
		this.imeVlasnika="";
		this.prezimeVlasnika="";
		
	}
	public Automobil(String marka,String model,int godiste,int kubikaza,String ime,String prezime)
	{
		this(marka,model);
		
		this.godiste=godiste;
		this.kubikaza=kubikaza;
		this.imeVlasnika=ime;
		this.prezimeVlasnika=prezime;
	}
	
	
	@Override
	public String toString()
	{
		return "Marka: "+this.getMarka()+" Model: "+this.getModel()+" Godiste: "+this.getGodiste()+" Kubikaza: "+this.getKubikaza()+" Ime Vlasnika: "+this.getImeVlasnika()+" Prezime Vlasnika: "+this.getPrezimeVlasnika();
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (this.getClass() != obj.getClass())
			return false;
		Automobil other = (Automobil) obj;
		return godiste == other.godiste && Objects.equals(imeVlasnika, other.imeVlasnika) && kubikaza == other.kubikaza
				&& Objects.equals(marka, other.marka) && Objects.equals(model, other.model)
				&& Objects.equals(prezimeVlasnika, other.prezimeVlasnika);
	}
	
	
	
	

}
