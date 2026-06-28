package veterinaria;

public class Propietario extends Persona {

    private String telefono;

    public Propietario(
            String nombre,
            String apellido,
            String telefono) {

        super(nombre, apellido);

        this.telefono = telefono;
    }

    public String getTelefono() {
        return telefono;
    }

    @Override
    public String mostrarInformacion() {

        return "Propietario: "
                + getNombre()
                + " "
                + getApellido();
    }
}