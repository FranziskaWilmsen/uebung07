package h3;

public class Mensch {
	
	String name="Anna";
	int gebJahr= 2010;
	int alter= 15;
	
	public void setName (String name) {
		this.name=name;
	}
	public void setGebJahr (int gebJahr) {
		this.gebJahr=gebJahr;
	}
	
	public void setAlter () {
		 this.alter = 2025-gebJahr;
	}
	
	public String getName () {
		return name;
	}
	public int getGebJahr () {
		return gebJahr;
	}
	
	public int getAlter () {
		return alter;
	}
	

}
