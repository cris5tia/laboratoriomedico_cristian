package clases2;
import javax.swing.JOptionPane;

public class Medico extends EmpleadoPlanilla {
    private String especialidad;
    private String numeroConsultorio;
    /* gets sets */
    public void setNumConsultorio(String numConsultorio){
        this.numeroConsultorio = numConsultorio;
    }
    public void setEspecialidad(String especialidad){
        this.especialidad = especialidad;
    }
    public String getEspecialidad(){
        return especialidad;
    }
    public String getNumConsultorio(){
        return numeroConsultorio;
    }
    public Medico(){}
    @Override
    public void registrarDatos(){
        super.registrarDatos();
        especialidad = JOptionPane.showInputDialog("Digite la especialidad:");
        numeroConsultorio = JOptionPane.showInputDialog("Digite el número de consultorio:");
    }
    @Override
    public void imprimirDatosPersona(String datos){
        super.imprimirDatosPersona(datos);
        datos = "Especialidad: " + especialidad + "\n" + "Consultorio: " + numeroConsultorio + "\n";
        System.out.println(datos);
    }
}
