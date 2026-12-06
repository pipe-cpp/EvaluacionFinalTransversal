package cuarteto.proyectoexamen.model;

public class Cliente {

    private String rut;
    private String nombre;
    private String direccion;
    private String telefono;

    public Cliente() {
    }

    public Cliente(String rut, String nombre, String direccion, String telefono) {
        setRut(rut);
        setNombre(nombre);
        setDireccion(direccion);
        setTelefono(telefono);

    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {

        if (rut == null) {
            throw new IllegalArgumentException(
                    "El RUT no puede estar vacío.");
        }

        if (rut.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT no puede estar vacío");
        }


        if (rut.length() < 8) {
            throw new IllegalArgumentException("El RUT es demasiado corto");
        }

        if (rut.length() > 10) {
            throw new IllegalArgumentException("El RUT es demasiado largo");
        }

        if (!rut.contains("-")) {
            throw new IllegalArgumentException("El RUT debe contener un guion");
        }


        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {

        if (nombre == null) {
            throw new IllegalArgumentException(
                    "El nombre no puede estar vacío.");
        }
        if (nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }

        if (nombre.length() < 2) {
            throw new IllegalArgumentException("El nombre es demasiado corto");
        }

        if (nombre.length() > 100) {
            throw new IllegalArgumentException("El nombre es demasiado largo");
        }

        for (int i = 0; i <= 9; i++) {
            if (nombre.contains("" + i)) {
                throw new IllegalArgumentException("El nombre no puede contener números");
            }
        }

        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {

        if (direccion == null){
            throw new IllegalArgumentException(
                    "La dirección no puede estar vacía.");}


        if (direccion.trim().isEmpty()) {
            throw new IllegalArgumentException("La dirección no puede estar vacía");
        }

        if (direccion.length() < 5) {
            throw new IllegalArgumentException("La dirección es demasiado corta");
        }

        if (direccion.length() > 200) {
            throw new IllegalArgumentException("La dirección es demasiado larga");
        }

        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {

        if (telefono == null) {
            throw new IllegalArgumentException(
                    "El teléfono no puede estar vacío.");}

        if (telefono.trim().isEmpty()) {
            throw new IllegalArgumentException("El teléfono no puede estar vacío");
        }

        String telefonoNormalizado = telefono.trim();
        if (!telefonoNormalizado.matches("(?:\\+?56)?9\\d{8}")) {
            throw new IllegalArgumentException(
                    "El teléfono debe tener 9 dígitos, opcionalmente con prefijo +56.");
        }

        this.telefono = telefonoNormalizado;
    }
}


