package clases1;
import javax.swing.JOptionPane;

public class Persona {
    private String dni;
    private String ciudadProceden;
    private String nombre1;
    private String fechaNaci;
    private String apelido;
    private String direccion;
    public Persona() {}
    /* gets sets */
    public String getNombre(){
        return nombre1;
    }
    public String getDni(){
        return dni;
    }
    public String getApellido(){
        return apelido;
    }
    public void setNombre(String nombre){
        this.nombre1 = nombre;
    }
    public void setApellido(String apellido){
        this.apelido = apellido;
    }
    public String getFechaNacimiento(){
        return fechaNaci;
    }
    public void setFechaNacimiento(String fechaNacimiento){
        this.fechaNaci = fechaNacimiento;
    }
    
    public String getDireccion(){
        return direccion;
    }
    public void setDireccion(String direccion){
        this.direccion = direccion;
    }
    public String getCiudadProcedencia(){
        return ciudadProceden;
    }
    /* metodos */
    public void setCiudadProcedencia(String ciudadProcedencia){
        this.ciudadProceden = ciudadProcedencia;
    }
    public void imprimirDatosPersona(String datos) {
        datos = "DNI: " + dni + "\n"
                + "Nombre: " + nombre1 + "\n"
                + "Apellido: " + apelido + "\n"
                + "Fecha de Nacimiento: " + fechaNaci + "\n"
                + "Dirección: " + direccion + "\n"
                + "Ciudad de Procedencia: " + ciudadProceden + "\n";
        System.out.println(datos);
    }
    public void setDni(String dni){
        this.dni = dni;
    }
    public void registrarDatos(){
        dni = JOptionPane.showInputDialog("Digite el número de DNI:");
        nombre1 = JOptionPane.showInputDialog("Digite el nombre:");
        apelido = JOptionPane.showInputDialog("Digite el apellido:");
        fechaNaci = JOptionPane.showInputDialog("Digite la fecha de nacimiento:");
        direccion = JOptionPane.showInputDialog("Digite la dirección:");
        ciudadProceden = JOptionPane.showInputDialog("Digite la ciudad de procedencia:");
    }
}
