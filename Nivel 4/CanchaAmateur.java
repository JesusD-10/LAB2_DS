class CanchaAmateur extends ClubAmateur {
    String tipoCancha;
    String estado;
    int capacidad;

    public CanchaAmateur(String nombre, int jugadores, String tipo,
                         int duracion, String superficie, String arbitraje,
                         String nombreClub, String barrio, int antiguedad,
                         String tipoCancha, String estado, int capacidad) {

        super(nombre, jugadores, tipo, duracion, superficie, arbitraje,
                nombreClub, barrio, antiguedad);

        this.tipoCancha = tipoCancha;
        this.estado = estado;
        this.capacidad = capacidad;
    }

    public void mostrar() {
        System.out.println("Cancha: " + tipoCancha + " - Estado: " + estado);
    }
}