public class Rettangolo {
    // Crea variabili altezza e larghezza
    private double base;
    private double altezza;

    // Crea almeno un metodo costruttore
    public Rettangolo(double base){
        this.base = base;
        this.altezza = 10;
    }

    public Rettangolo(){
        this.base = 20;
        this.altezza = 40;
    }

    // Crea un metodo calcolaArea()

    // Crea un metodo calcolaPerimetro()

    // Inserisci metodi accessori
    public double getBase(){
        return base;
    }

    public double getAltezza(){
        return altezza;
    }

    public void setAltezza(double altezza){
        this.altezza = altezza;
        System.out.println("Il nuovo valore dell'altezza è stato impostato a: " + altezza);
    }



}
