package clases1;
import java.util.ArrayList;
import java.util.HashMap;
import javax.swing.JOptionPane;

import clases2.EmpleadoEventual;
import clases2.EmpleadoPlanilla;
import clases2.Medico;

public class ModeloDatos {
    private HashMap<String, Medico> mapMedicos;
    private HashMap<String, Paciente> mapPacientes;
    private HashMap<String, EmpleadoPlanilla> mapEmpleadosPlanilla;
    private HashMap<String, EmpleadoEventual> mapEmpleadosEventuales;
    private ArrayList<CitaMedica> listaCitasMedicas;

    
    public void registrarPersona(Persona p) {
        if (p == null || p.getDni() == null || p.getDni().trim().isEmpty()){
            JOptionPane.showMessageDialog(null, "El documento no puede quedar vacío.");
            return;
        }
        String dni = p.getDni();
        if (mapPacientes.containsKey(dni) ||
                mapEmpleadosEventuales.containsKey(dni) ||
                mapEmpleadosPlanilla.containsKey(dni) ||
                mapMedicos.containsKey(dni)) {
            JOptionPane.showMessageDialog(null, "Ya existe una persona registrada con ese documento.");
            return;
        }
        if (p instanceof Paciente) {
            mapPacientes.put(dni, (Paciente) p);
            JOptionPane.showMessageDialog(null, "Paciente registrado.");
            System.out.println("Se ha registrado el paciente satisfactoriamente.\n");
            return;
        }
        if (p instanceof EmpleadoEventual) {
            mapEmpleadosEventuales.put(dni, (EmpleadoEventual) p);
            JOptionPane.showMessageDialog(null, "Empleado eventual registrado.");
            System.out.println("Se ha registrado el empleado eventual satisfactoriamente.\n");
            return;
        }
        if (p instanceof Medico) {
            mapMedicos.put(dni, (Medico) p);
            JOptionPane.showMessageDialog(null, "Médico registrado.");
            System.out.println("Se ha registrado el médico " + p.getNombre() + " satisfactoriamente.\n");
            return;
        }
        if (p instanceof EmpleadoPlanilla) {
            mapEmpleadosPlanilla.put(dni, (EmpleadoPlanilla) p);
            JOptionPane.showMessageDialog(null, "Empleado por planilla registrado.");
            System.out.println("Se ha registrado el empleado por planilla satisfactoriamente.\n");
            return;
        }
        JOptionPane.showMessageDialog(null, " REGISTRO DENEGADO.");
    }
    public ModeloDatos() {
        mapPacientes = new HashMap<>();
        mapEmpleadosEventuales = new HashMap<>();
        mapEmpleadosPlanilla = new HashMap<>();
        mapMedicos = new HashMap<>();
        listaCitasMedicas = new ArrayList<>();
    }
    public void registrarCitaMedica(CitaMedica miCita){
        listaCitasMedicas.add(miCita);
        JOptionPane.showMessageDialog(null, "Cita médica registrada.");
        System.out.println("Se ha registrado la cita satisfactoriamente");
    }
    public void imprimirPacientes(){
        if (mapPacientes.isEmpty()){
            JOptionPane.showMessageDialog(null, "No hay pacientes registrados.");
            return;
        }
        System.out.println("\nPACIENTES REGISTRADOS");
        for (Paciente p : mapPacientes.values())
            p.imprimirDatosPersona("");
        System.out.println("*****************");
    }
    public Paciente consultarPaciente(String documento){
        return mapPacientes.get(documento);
    }
    public EmpleadoEventual consultarEmpleadoEventual(String documento){
        return mapEmpleadosEventuales.get(documento);
    }
    public EmpleadoPlanilla consultarEmpleadoPlanilla(String documento){
        return mapEmpleadosPlanilla.get(documento);
    }
    public Medico consultarMedico(String documento){
        return mapMedicos.get(documento);
    }
    public void imprimirEmpleadosPlanilla(){
        if (mapEmpleadosPlanilla.isEmpty() && mapMedicos.isEmpty()){
            JOptionPane.showMessageDialog(null, "No hay empleados por planilla ni médicos registrados.");
            return;
        }
        System.out.println("\nEMPLEADOS POR PLANILLA REGISTRADOS");
        for (EmpleadoPlanilla e : mapEmpleadosPlanilla.values())
            e.imprimirDatosPersona("");
        System.out.println("*****************");

        System.out.println("\nMÉDICOS REGISTRADOS (EMPLEADOS DE PLANILLA)");
        for (Medico m : mapMedicos.values())
            m.imprimirDatosPersona("");
        System.out.println("*****************");
    }
    public void imprimirEmpleadosEventuales(){
        if (mapEmpleadosEventuales.isEmpty()){
            JOptionPane.showMessageDialog(null, "No hay empleados eventuales registrados.");
            return;
        }
        System.out.println("\nEMPLEADOS EVENTUALES REGISTRADOS");
        for (EmpleadoEventual e : mapEmpleadosEventuales.values())
            e.imprimirDatosPersona("");
        System.out.println("*****************");
    }
    public void imprimirMedicos(){
        if (mapMedicos.isEmpty()){
            JOptionPane.showMessageDialog(null, "No hay médicos registrados.");
            return;
        }
        System.out.println("\nMÉDICOS REGISTRADOS");
        for (Medico m : mapMedicos.values())
            m.imprimirDatosPersona("");
        System.out.println("*****************");
    }
    public void imprimirCitasMedicas(){
        if (listaCitasMedicas.isEmpty()){
            JOptionPane.showMessageDialog(null, "No hay citas médicas registradas.");
            return;
        }
        System.out.println("\nCITAS MÉDICAS REGISTRADAS");
        for (CitaMedica c : listaCitasMedicas)
            c.imprimirInformacionCita();
        System.out.println("*****************");
    }
}
