import java.sql.Date;

public class Funcionario {
    private int id;
    private int idTipoDocumento;
    private String numeroId;
    private String nombres;
    private String apellidos;
    private int idEstadoCivil;
    private String sexo;
    private String direccion;
    private String telefono;
    private Date fechaNacimiento;

    public Funcionario() {}

    public Funcionario(int idTipoDocumento, String numeroId, String nombres, String apellidos,
                       int idEstadoCivil, String sexo, String direccion, String telefono, Date fechaNacimiento) {
        this.idTipoDocumento = idTipoDocumento;
        this.numeroId = numeroId;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.idEstadoCivil = idEstadoCivil;
        this.sexo = sexo;
        this.direccion = direccion;
        this.telefono = telefono;
        this.fechaNacimiento = fechaNacimiento;
    }

    public Funcionario(int id, int idTipoDocumento, String numeroId, String nombres, String apellidos,
                       int idEstadoCivil, String sexo, String direccion, String telefono, Date fechaNacimiento) {
        this(idTipoDocumento, numeroId, nombres, apellidos, idEstadoCivil, sexo, direccion, telefono, fechaNacimiento);
        this.id = id;
    }

    // getters y setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdTipoDocumento() { return idTipoDocumento; }
    public void setIdTipoDocumento(int idTipoDocumento) { this.idTipoDocumento = idTipoDocumento; }
    public String getNumeroId() { return numeroId; }
    public void setNumeroId(String numeroId) { this.numeroId = numeroId; }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public int getIdEstadoCivil() { return idEstadoCivil; }
    public void setIdEstadoCivil(int idEstadoCivil) { this.idEstadoCivil = idEstadoCivil; }
    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public Date getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(Date fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    @Override
    public String toString() {
        return "Funcionario{" +
                "id=" + id +
                ", tipo=" + idTipoDocumento +
                ", numeroId='" + numeroId + '\'' +
                ", nombres='" + nombres + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", estado=" + idEstadoCivil +
                ", sexo='" + sexo + '\'' +
                ", direccion='" + direccion + '\'' +
                ", telefono='" + telefono + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                '}';
    }
}
