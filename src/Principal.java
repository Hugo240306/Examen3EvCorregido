import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean bandera = true;
        while (bandera) {

            System.out.println("MENU");
            System.out.println("Opcion 1: Contratar jugador");
            System.out.println("Opcion 2: Contratar tecnico");
            System.out.println("Opcion 3: eliminar profesional");
            System.out.println("Opcion 4: ver nominas");
            System.out.println("Opcion 5: salir");
            int opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Ingrese el nombre del jugador");
                    String nombreJugador = sc.next();
                    System.out.println("Ingrese el salario del jugador");
                    double salarioJugador = sc.nextDouble();
                    System.out.println("Ingrese la posicion del jugador");
                    Posicion posicionJugador= Posicion.valueOf(sc.next());

                    Jugador jugador= new Jugador(nombreJugador, salarioJugador, posicionJugador);

                    try {
                        GestorClub.contratarJugador(jugador);
                    }catch (PresupuestoExcedidoException e) {
                        System.err.println(e.getMessage());
                    }

                    break;
                case 2:
                    System.out.println("Ingrese el nombre del tecnico");
                    String nombreTecnico = sc.next();
                    System.out.println("Ingrese el salario del tecnico");
                    double salarioTecnico = sc.nextDouble();
                    System.out.println("Ingrese el puesto del tecnico");
                    String puestoTecnico = sc.next();

                    Tecnico tecnico=new Tecnico(nombreTecnico, salarioTecnico, puestoTecnico);

                    try{
                        GestorClub.contratarTecnico(tecnico);
                    }catch (PresupuestoExcedidoException e) {
                        System.err.println(e.getMessage());
                    }

                    break;
                case 3:
                    System.out.println("Ingrese el nombre del profesional");
                    String nombreProfesional = sc.next();

                    try{
                        GestorClub.eliminarProfesional(nombreProfesional);
                    }catch (ProfesionalNoEncontradoException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 4:
                    GestorClub.verNominas();
                    break;
                case 5:
                    bandera = false;
                    break;
                default:
                    System.out.println("Opcion no valida");
                    break;
            }
        }
    }
}
