public class Datospersonales {
    private String nombre;
    private int edad;
    private String sexo;
    

    public Datospersonales(String nombre, int edad,  String sexo) {
        this.nombre = nombre;
        this.edad = edad;
        this.sexo = sexo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre;
        } else {
            System.out.println("El nombre no puede ser nulo o vacío.");
        }
        
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
         if (edad >= 0 && edad <= 150) {
            this.edad = edad;
        } else {
            System.out.println("La edad no puede ser negativa o exceder 150 años.");
        }
        
    }


    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

   
    

    
}
