
public class RegistrarVenta {

    private String nombreCliente;
    private String dni;

    private int cementoMultip;
    private int piedraMultip;
    private int arenaGruesaMultip;
    private int arenaFinaMultip;

    private final int cementoValor = 28;
    private final int piedraValor = 7;
    private final int arenaGruesaValor = 7;
    private final int arenaFinaValor = 7;

    // GET Y SET
    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public int getCementoMultip() {
        return cementoMultip;
    }

    public void setCementoMultip(int cementoMultip) {
        this.cementoMultip = cementoMultip;
    }

    public int getPiedraMultip() {
        return piedraMultip;
    }

    public void setPiedraMultip(int piedraMultip) {
        this.piedraMultip = piedraMultip;
    }

    public int getArenaGruesaMultip() {
        return arenaGruesaMultip;
    }

    public void setArenaGruesaMultip(int arenaGruesaMultip) {
        this.arenaGruesaMultip = arenaGruesaMultip;
    }

    public int getArenaFinaMultip() {
        return arenaFinaMultip;
    }

    public void setArenaFinaMultip(int arenaFinaMultip) {
        this.arenaFinaMultip = arenaFinaMultip;
    }

    // CÁLCULOS
    public int getCementoTotal() {
        return cementoMultip * cementoValor;
    }

    public int getPiedraTotal() {
        return piedraMultip * piedraValor;
    }

    public int getArenaGruesaTotal() {
        return arenaGruesaMultip * arenaGruesaValor;
    }

    public int getArenaFinaTotal() {
        return arenaFinaMultip * arenaFinaValor;
    }

    public int getTotal() {
        return getCementoTotal() + getPiedraTotal() +
               getArenaGruesaTotal() + getArenaFinaTotal();
    }
}
