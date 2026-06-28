package veterinaria;

public class Veterinario extends Persona {

    private String especialidad;

    public Veterinario(
            String nombre,
            String apellido,
            String especialidad) {

        super(nombre, apellido);

        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    @Override
    public String mostrarInformacion() {

        return "Veterinario: "
                + getNombre()
                + " "
                + getApellido()
                + " - "
                + especialidad;
    }
}