import java.util.ArrayList;

public class GestorClub {
    private static final double PRESUPUESTO_MAXIMO=10000;

    public static ArrayList<Profesional> trabajadores =new ArrayList<>();

    public static void contratarJugador(Jugador jugador) throws PresupuestoExcedidoException{
        double pagos=0.0;
        for (Profesional profesional: trabajadores){
            pagos+=profesional.getSalarioBase();
        }
        pagos+=jugador.getSalarioBase();
        if(pagos>PRESUPUESTO_MAXIMO){
            throw new PresupuestoExcedidoException("El presupuesto máximo está siendo superado");
        }else{
            trabajadores.add(jugador);
            System.out.println("Jugador " + jugador.getNombre() + " contratado");
        }
    }

    public static void contratarTecnico(Tecnico tecnico) throws PresupuestoExcedidoException{
        double pagos=0.0;
        for (Profesional profesional: trabajadores){
            pagos+=profesional.getSalarioBase();
        }
        pagos+=tecnico.getSalarioBase();
        if(pagos>PRESUPUESTO_MAXIMO){
            throw new PresupuestoExcedidoException("El presupuesto máximo está siendo superado");
        }else {
            trabajadores.add(tecnico);
            System.out.println("Tecnico " + tecnico.getNombre() + " contratado");
        }
    }

    public static void eliminarProfesional(String nombre) throws ProfesionalNoEncontradoException{
        for(Profesional profesional: trabajadores){
            if(profesional.getNombre().equals(nombre)){
                trabajadores.remove(profesional);
                System.out.println("Profesional " + nombre + " eliminado");
                return;
            }

        }throw new ProfesionalNoEncontradoException("Profesional no encontrado");

    }

    public static void verNominas(){
    double pagosTotal=0.0;
        System.out.println(trabajadores);
    for(Profesional profesional: trabajadores){
        pagosTotal+=profesional.getSalarioBase()+ profesional.Bonificable();
    }
        System.out.println("Profesional Total: " + pagosTotal);
    }

}
