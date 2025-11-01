package clases2;
import javax.swing.JOptionPane;

public class EmpleadoEventual extends Empleado {
    private String fechaTerminoContrato;
    private double hoPorHora;
    
    public EmpleadoEventual(){}
    public void setFechaTerminoContrato(String fechaTerminoContrato){
        this.fechaTerminoContrato = fechaTerminoContrato;
    }
    public void setHonorariosPorHora(double honorariosPorHora){
        this.hoPorHora = honorariosPorHora;
    }
    public double getHonorariosPorHora(){
        return hoPorHora;
    }
    public String getFechaTerminoContrato(){
        return fechaTerminoContrato;
    }
    @Override
    public void imprimirDatosPersona(String datos){
        super.imprimirDatosPersona(datos);
        datos = "Honorarios por hora: " + hoPorHora + "\n" + "Fecha de término del contrato: " + fechaTerminoContrato + "\n";
        System.out.println(datos);
    }
    @Override
    public void registrarDatos(){
        super.registrarDatos();
        hoPorHora = Double.parseDouble(JOptionPane.showInputDialog("Digite los honorarios por hora:"));
        fechaTerminoContrato = JOptionPane.showInputDialog("Digite la fecha de término del contrato:");
    }
}

