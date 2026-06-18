public class Jugador extends Profesional{

    private Posicion posicion;

    public Jugador(String nombre, double salarioBase, Posicion posicion) {
        super(nombre, salarioBase);
        this.posicion = posicion;
    }

    public Posicion getPosicion() {
        return posicion;
    }

    public void setPosicion(Posicion posicion) {
        this.posicion = posicion;
    }

    @Override
    public String toString() {
        return "Jugador{" +
                "salarioBase=" + salarioBase +
                ", nombre='" + nombre + '\'' +
                ", posicion=" + posicion +
                '}';
    }

    @Override
    public double Bonificable() {
        return salarioBase*0.10;
    }
}
