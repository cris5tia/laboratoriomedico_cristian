package clases1;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Paciente extends Persona {
    private String grupoSanguineo;
    private String sexo;
    private String numeroHistoClini;
    private ArrayList<String> listAlergias;

    public Paciente() {
        listAlergias = new ArrayList<String>();
    }
    public String getNumHistoriaClinica(){
        return numeroHistoClini;
    }
    public void setNumHistoriaClinica(String numHistoriaClinica){
        this.numeroHistoClini = numHistoriaClinica;
    }
    public String getSexo(){
        return sexo;
    }
    public void setSexo(String sexo){
        this.sexo = sexo;
    }
    public String getGrupoSanguineo(){
        return grupoSanguineo;
    }
    
    public void setGrupoSanguineo(String grupoSanguineo){
        this.grupoSanguineo = grupoSanguineo;
    }
    public ArrayList<String> getListaAlergias(){
        return listAlergias;
    }
    public void setListaAlergias(ArrayList<String> listaAlergias){
        this.listAlergias = listaAlergias;
    }
    /* metodos de sobreescritura */
    @Override
    public void imprimirDatosPersona(String datos){
        super.imprimirDatosPersona(datos);
        datos = "Número historia clínica: " + numeroHistoClini + "\n"
                + "Sexo: " + sexo + "\n"
                + "Grupo sanguíneo: " + grupoSanguineo + "\n";
        System.out.println(datos);
        if (!listAlergias.isEmpty()){
            System.out.println("Lista de medicamentos a los que es alergico:");
            for (String alergia : listAlergias){
                System.out.println("- " + alergia);
            }
        }
    }
    @Override
    public void registrarDatos() {
        super.registrarDatos();
        try {
            numeroHistoClini = JOptionPane.showInputDialog("Digite el número de historia clínica:");
            if (numeroHistoClini == null || numeroHistoClini.trim().isEmpty()) {
                throw new Exception("Historia clínica no puede estar vacía.");
            }
            sexo = JOptionPane.showInputDialog("Digite el sexo:");
            grupoSanguineo = JOptionPane.showInputDialog("Digite el grupo sanguíneo:");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en registrar paciente: " + e.getMessage());
        }
        String resp = JOptionPane.showInputDialog("¿El paciente tiene alergias? (si/no)");
        if (resp != null && resp.equalsIgnoreCase("si")) {
            String alergia;
            do {
                alergia = JOptionPane.showInputDialog("Digite el nombre del medicamento al que es alergico:");
                listAlergias.add(alergia);
                resp = JOptionPane.showInputDialog("¿Desea ingresar otra alergia? (si/no)");
            } while (resp.equalsIgnoreCase("si"));
        }
    }
    
}
