package clases2;
import javax.swing.JOptionPane;

public class EmpleadoPlanilla extends Empleado {
    private double porcenHrExtra;
    private double salarioMensual1;

    /* sets gets */
    public void setSalarioMensual(double salarioMensual){
        this.salarioMensual1 = salarioMensual;
    }
    
    public double getSalarioMensual(){
        return salarioMensual1;
    }
    public double getPorcentajeAdicionalHoraExtra(){
        return porcenHrExtra;
    }
    public EmpleadoPlanilla(){}
    public void setPorcentajeAdicionalHoraExtra(double porcentajeAdicionalHoraExtra){
        this.porcenHrExtra = porcentajeAdicionalHoraExtra;
    }
    @Override
    public void registrarDatos(){
        super.registrarDatos();
        salarioMensual1 = Double.parseDouble(JOptionPane.showInputDialog("Digite el salario mensual:"));
        porcenHrExtra = Double.parseDouble(JOptionPane.showInputDialog("Digite el porcentaje adicional por hora extra:"));
    }
    @Override
    public void imprimirDatosPersona(String datos){
        super.imprimirDatosPersona(datos);
        datos = "Salario mensual: " + salarioMensual1 + "\n" + "Porcentaje adicional por hora extra: " + porcenHrExtra + "\n";
        System.out.println(datos);
    }
}
