public class Moto extends Vehiculo {
    private Integer cilindraje;
    public Moto (String marca, String modelo, Integer cilindraje) {
        super(marca, modelo);
        this.cilindraje = cilindraje;
    }
    public Integer getCilindraje() {
        return cilindraje;
    }
    public void mostrarInfo() {
        System.out.println("La cilindraje de su moto es:"+ cilindraje+ " su moto es marca:"+ getMarca()+ " y su modelo es:"+ getModelo());
    }
}
