
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        RegistrarVenta ultimaVenta = null;

        int opcion;

        do {
            System.out.println("-------------Panel de Ventas-------------------");
            System.out.println("PAVCEL E.I.R.L");
            System.out.println("1. ingresar una nueva venta");
            System.out.println("2. revisar ultima venta");
            System.out.println("-------------------------------------------------");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    RegistrarVenta venta = new RegistrarVenta();

                    System.out.print("Ingrese el nombre del cliente: ");
                    venta.setNombreCliente(sc.nextLine());

                    // VALIDAR DNI (solo números)
                    while (true) {
                        System.out.print("Ingrese su DNI: ");
                        String dni = sc.nextLine();

                        if (dni.matches("\\d+")) {
                            venta.setDni(dni);
                            break;
                        } else {
                            System.out.println("Inténtelo nuevamente...");
                        }
                    }

                    int estadoCompra = 0;

                    while (estadoCompra != 1) {

                        System.out.println("\n---------------Tabla de precios--------------");
                        System.out.println("1. Cemento bolsa 25 kg ............ S/.28");
                        System.out.println("2. Piedra chancada 40kg ........... S/.7");
                        System.out.println("3. Arena Gruesa 40kg .............. S/.7");
                        System.out.println("4. Arena Fina 40kg ................ S/.7");
                        System.out.println("_____________________________________________");
                        System.out.println("5. Cerrar Compra");

                        int opcionProducto = sc.nextInt();

                        switch (opcionProducto) {

                            case 1:
                                System.out.print("Elije la cantidad deseada: ");
                                venta.setCementoMultip(venta.getCementoMultip() + sc.nextInt());
                                break;

                            case 2:
                                System.out.print("Elije la cantidad deseada: ");
                                venta.setPiedraMultip(venta.getPiedraMultip() + sc.nextInt());
                                break;

                            case 3:
                                System.out.print("Elije la cantidad deseada: ");
                                venta.setArenaGruesaMultip(venta.getArenaGruesaMultip() + sc.nextInt());
                                break;

                            case 4:
                                System.out.print("Elije la cantidad deseada: ");
                                venta.setArenaFinaMultip(venta.getArenaFinaMultip() + sc.nextInt());
                                break;

                            case 5:
                                estadoCompra = 1;
                                break;

                            default:
                                System.out.println("Opción inválida");
                        }
                    }

                    EmisionRecibo recibo = new EmisionRecibo();
                    recibo.mostrarRecibo(venta);

                    ultimaVenta = venta;
                    break;

                case 2:
                    if (ultimaVenta != null) {
                        EmisionRecibo r = new EmisionRecibo();
                        r.mostrarRecibo(ultimaVenta);
                    } else {
                        System.out.println("Aun no se ha emitido ningun recibo.");
                    }
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (true);
    }
}