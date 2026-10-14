class Auto {
  // Attributi
  private String marca;
  private String modello;
  private int velocità;

  // Costruttore
  public Auto(String marca) {
    this.marca = marca;
    this.velocità = 0;
  }

  public Auto(String marca, String modello) {
    this.marca = marca;
    this.modello = modello;
    this.velocità = 0;
  }

  // Metodi
  public void accelera() {
    velocità += 10;
    System.out.println("Vroom! Velocità: " + velocità);
  }

  public void frena() {
    if (velocità > 0)
      velocità -= 10;
    System.out.println("Frenata! Velocità: " + velocità);
  }
}

public class Main {
    public static void main(String[] args){
        // Creazione di un'istanza
        Auto cinquecentoAbart = new Auto("Fiat");
        cinquecentoAbart.accelera(); // Output: Vroom! Velocità: 10

        Auto a6 = new Auto("Audi", "A6");
        a6.accelera(); // Output: Vroom! Velocità: 10
        a6.accelera(); // Output: Vroom! Velocità: 20
    }
}
