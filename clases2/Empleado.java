package clases2;
import javax.swing.JOptionPane;

import clases1.Persona;
public class Empleado extends Persona {
    private String cargo;
    private String fechaIngreso;
    private String codEmpleado;
    private String area;
    private int numHrExtra;
    public Empleado(){}
    /* gets sets */
    public String getCodigoEmpleado(){
        return codEmpleado;
    }
    public int getNumHorasExtras(){
        return numHrExtra;
    }
    public void setNumHorasExtras(int numHorasExtras){
        this.numHrExtra = numHorasExtras;
    }
    public String getFechaIngreso(){
        return fechaIngreso;
    }
    
    public void setFechaIngreso(String fechaIngreso){
        this.fechaIngreso = fechaIngreso;
    }
    public String getArea(){
        return area;
    }
    public void setCodigoEmpleado(String codigoEmpleado){
        this.codEmpleado = codigoEmpleado;
    }
    public void setArea(String area){
        this.area = area;
    }
    public String getCargo() {
        return cargo;
    }
    public void setCargo(String cargo){
        this.cargo = cargo;
    }
    /* metodos */
    @Override
    public void registrarDatos(){
        super.registrarDatos();
        try {
            codEmpleado = JOptionPane.showInputDialog("Digite el código del empleado:");
            numHrExtra = Integer.parseInt(JOptionPane.showInputDialog("Digite el número de horas extras:"));
            fechaIngreso = JOptionPane.showInputDialog("Digite la fecha de ingreso:");
            area = JOptionPane.showInputDialog("Digite el área:");
            cargo = JOptionPane.showInputDialog("Digite el cargo:");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Debe ingresar un número válido para las horas extras.");
        }
    }
    @Override
    public void imprimirDatosPersona(String datos){
        super.imprimirDatosPersona(datos);
        datos = "Código Empleado: " + codEmpleado + "\n"
                + "Horas extras: " + numHrExtra + "\n"
                + "Fecha de ingreso: " + fechaIngreso + "\n"
                + "Área: " + area + "\n"
                + "Cargo: " + cargo + "\n";
        System.out.println(datos);
    }
    
}
