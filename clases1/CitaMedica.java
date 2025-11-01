package clases1;
import clases2.Medico;

public class CitaMedica {
    private String fechaa;
    private String horaa;
    private String motivo;
    private Paciente pacientee;
    private Medico medicoo;
    /* gets sets */
    public void setHora(String hora) {
        this.horaa = hora;
    }
    public String getMotivo() {
        return motivo;
    }
    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }
    public Paciente getPaciente() {
        return pacientee;
    }
    public void setPaciente(Paciente paciente) {
        this.pacientee = paciente;
    }
    public String getFecha() {
        return fechaa;
    }
    public void setFecha(String fecha) {
        this.fechaa = fecha;
    }
    public String getHora() {
        return horaa;
    }
    public Medico getMedico() {
        return medicoo;
    }
    public void setMedico(Medico medico) {
        this.medicoo = medico;
    }
    /* metodos */
    public void imprimirInformacionCita() {
        System.out.println("CITAS MÉDICAS PROGRAMADAS");
        System.out.println("Paciente: " + pacientee.getNombre() + " " + pacientee.getApellido());
        System.out.println("Médico: " + medicoo.getNombre() + " " + medicoo.getApellido());
        System.out.println("Fecha consulta: " + fechaa + " - Hora: " + horaa);
        System.out.println("Motivo consulta: " + motivo);
        System.out.println("Lugar: La cita será en el consultorio " + medicoo.getNumConsultorio());
        System.out.println("******************\n");
    }
    public CitaMedica(String fecha, String hora, String motivo, Paciente paciente, Object m) {
        this.fechaa = fecha;
        this.horaa = hora;
        this.motivo = motivo;
        this.pacientee = paciente;
        this.medicoo = (Medico) m;
    }
}
