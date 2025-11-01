package Funcion;
import javax.swing.JOptionPane;

import clases1.CitaMedica;
import clases1.ModeloDatos;
import clases1.Paciente;
import clases1.Persona;
import clases2.EmpleadoEventual;
import clases2.EmpleadoPlanilla;
import clases2.Medico;

public class Procesos {
    ModeloDatos miModeloDatos;
    public Procesos() {
        miModeloDatos = new ModeloDatos();
        menuPrincipal();
    }
    public void registrarPaciente() {
        Paciente p = new Paciente();
        p.registrarDatos();
        miModeloDatos.registrarPersona(p);
    }
    public void registrarEmpleado() {
        int tipo = Integer.parseInt(JOptionPane.showInputDialog(
                "1. Empleado Eventual\n2. Empleado por Planilla"));
        if (tipo == 1) {
            EmpleadoEventual e = new EmpleadoEventual();
            e.registrarDatos();
            miModeloDatos.registrarPersona(e);
        } else {
            EmpleadoPlanilla e = new EmpleadoPlanilla();
            e.registrarDatos();
            miModeloDatos.registrarPersona(e);
        }
    }
    public void registrarMedico() {
        Medico m = new Medico();
        m.registrarDatos();
        miModeloDatos.registrarPersona(m);
    }
    public void menuPrincipal() {
        int opcion;
        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                "MENU HOSPITAL\n"
                        + "1. Registrar Paciente.\n"
                        + "2. Registrar Empleado.\n"
                        + "3. Registrar Médico.\n"
                        + "4. Registrar Cita Médica.\n"
                        + "5. Consultar Persona.\n"
                        + "6. Imprimir Información.\n"
                        + "7. Salir."));

            switch (opcion) {
                case 1:
                    registrarPaciente();
                    break;
                case 2:
                    registrarEmpleado();
                    break;
                case 3:
                    registrarMedico();
                    break;
                case 4:
                    registrarCitaMedica();
                    break;
                case 5:
                    consultarPersona();
                    break;
                case 6:
                    menuImpresion();
                    break;
                case 7:
                    JOptionPane.showMessageDialog(null, "Saliendo del sistema.");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Las opcion es incorrecta");
                    break;
            }
        } while (opcion != 7);
    }
    public void registrarCitaMedica() {
        String docPaciente = JOptionPane.showInputDialog("Documento del paciente:");
        Paciente p = miModeloDatos.consultarPaciente(docPaciente);
        if (p == null) {
            JOptionPane.showMessageDialog(null, "Paciente no encontrado.");
            System.out.println("EL PACIENTE NO REGISTRADO EN EL SISTEMA");
            return;
        }
        String docMedico = JOptionPane.showInputDialog("Documento del médico:");
        Medico m = miModeloDatos.consultarMedico(docMedico);
        if (m == null) {
            JOptionPane.showMessageDialog(null, "Médico no encontrado.");
            System.out.println("EL MÉDICO NO REGISTRADO EN EL SISTEMA");
            return;
        }
        String fecha = JOptionPane.showInputDialog("Fecha de la cita:");
        String hora = JOptionPane.showInputDialog("Hora:");
        String motivo = JOptionPane.showInputDialog("Motivo:");

        CitaMedica cita = new CitaMedica(fecha, hora, motivo, p, m);
        miModeloDatos.registrarCitaMedica(cita);
    }
    public void consultarPersona(){
        String doc = JOptionPane.showInputDialog("Digite documento de la persona a consultar:");
        Persona encontrada = miModeloDatos.consultarPaciente(doc);
        if (encontrada == null)
            encontrada = miModeloDatos.consultarEmpleadoEventual(doc);
        if (encontrada == null)
            encontrada = miModeloDatos.consultarEmpleadoPlanilla(doc);
        if (encontrada == null)
            encontrada = miModeloDatos.consultarMedico(doc);
        if (encontrada == null) {
            JOptionPane.showMessageDialog(null, "No se encontró ninguna persona con ese documento.");
            System.out.println("PACIENTE NO REGISTRADO EN EL SISTEMA");
        } else {
            encontrada.imprimirDatosPersona("");
        }
    }
    public void menuImpresion(){
        int op = Integer.parseInt(JOptionPane.showInputDialog(
            "MENU IMPRESIONES\n"
                        + "1. Listar Pacientes.\n"
                        + "2. Listar Empleados Eventuales.\n"
                        + "3. Listar Empleados Planilla.\n"
                        + "4. Listar Médicos.\n"
                        + "5. Listar Citas Médicas Programadas.\n"));
        switch (op) {
            case 1:
                miModeloDatos.imprimirPacientes();
                break;
            case 2:
                miModeloDatos.imprimirEmpleadosEventuales();
                break;
            case 3:
                miModeloDatos.imprimirEmpleadosPlanilla();
                break;
            case 4:
                miModeloDatos.imprimirMedicos();
                break;
            case 5:
                miModeloDatos.imprimirCitasMedicas();
                break;
            default:
                JOptionPane.showMessageDialog(null, "Las opcion es incorrecta");
                break;
        }
    }
}
