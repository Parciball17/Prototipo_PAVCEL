
public class EmisionRecibo {

    public void mostrarRecibo(RegistrarVenta venta) {

        System.out.println("_______________________________________________");
        System.out.println("-----------------   RECIVO ---------------------");
        System.out.println("PAVCEL E.I.R.L");
        System.out.println("RUC: 20535827703");
        System.out.println("");

        System.out.println("Cemento bolsa 25 kg x " + venta.getCementoMultip());
        System.out.println(venta.getCementoTotal());

        System.out.println("Piedra chancada 40kg x " + venta.getPiedraMultip());
        System.out.println(venta.getPiedraTotal());

        System.out.println("Arena Gruesa 40 Kg x " + venta.getArenaGruesaMultip());
        System.out.println(venta.getArenaGruesaTotal());

        System.out.println("Arena Fina 40kg x " + venta.getArenaFinaMultip());
        System.out.println(venta.getArenaFinaTotal());

        System.out.println(" -----------------------------------------------");
        System.out.println("                                   Total: " + venta.getTotal());
        System.out.println("______________________________________________");
        System.out.println("Gracias por su compra");
    }
}