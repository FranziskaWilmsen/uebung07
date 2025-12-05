package h3;

public class H3_main {

    public static void main(String[] args) {

    Mensch objekt = new Mensch();
        
        objekt.setName("Elsa");
        objekt.setGebJahr(2010);
        objekt.setAlter();

        System.out.println("Name: " + objekt.getName());
        System.out.println("Geburtsjahr: " + objekt.getGebJahr());
        System.out.println("Alter: " + objekt.getAlter());
    }
}
