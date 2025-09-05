public class Carro extends Vehiculo {
    private int numPuertas;
    public Carro (String marca, String modelo, int numPuertas) {
        super(marca, modelo);
        this.numPuertas = numPuertas;
    }
    public int getNumPuertas() {
        return numPuertas;
    }
    public void mostrarInfo() {
        System.out.println("El numero de puertas de su carro es:"+ numPuertas + " su carro es marca:"+ getMarca()+ " y su modelo es:"+ getModelo());
    }
}
