import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioDAO {

    public int insertar(Funcionario f) throws SQLException {
        String sql = "INSERT INTO Funcionario (id_tipo, numero_id, nombres, apellidos, id_estado, sexo, direccion, telefono, fecha_nacimiento) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, f.getIdTipoDocumento());
            ps.setString(2, f.getNumeroId());
            ps.setString(3, f.getNombres());
            ps.setString(4, f.getApellidos());
            ps.setInt(5, f.getIdEstadoCivil());
            ps.setString(6, f.getSexo());
            ps.setString(7, f.getDireccion());
            ps.setString(8, f.getTelefono());
            ps.setDate(9, f.getFechaNacimiento());
            int affected = ps.executeUpdate();
            if (affected == 0) return -1;
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
            return -1;
        }
    }

    public List<Funcionario> listarTodos() throws SQLException {
        List<Funcionario> lista = new ArrayList<>();
        String sql = "SELECT id_funcionario, id_tipo, numero_id, nombres, apellidos, id_estado, sexo, direccion, telefono, fecha_nacimiento FROM Funcionario";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Funcionario f = new Funcionario(
                        rs.getInt("id_funcionario"),
                        rs.getInt("id_tipo"),
                        rs.getString("numero_id"),
                        rs.getString("nombres"),
                        rs.getString("apellidos"),
                        rs.getInt("id_estado"),
                        rs.getString("sexo"),
                        rs.getString("direccion"),
                        rs.getString("telefono"),
                        rs.getDate("fecha_nacimiento")
                );
                lista.add(f);
            }
        }
        return lista;
    }

    public boolean actualizar(Funcionario f) throws SQLException {
        String sql = "UPDATE Funcionario SET id_tipo=?, numero_id=?, nombres=?, apellidos=?, id_estado=?, sexo=?, direccion=?, telefono=?, fecha_nacimiento=? WHERE id_funcionario=?";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, f.getIdTipoDocumento());
            ps.setString(2, f.getNumeroId());
            ps.setString(3, f.getNombres());
            ps.setString(4, f.getApellidos());
            ps.setInt(5, f.getIdEstadoCivil());
            ps.setString(6, f.getSexo());
            ps.setString(7, f.getDireccion());
            ps.setString(8, f.getTelefono());
            ps.setDate(9, f.getFechaNacimiento());
            ps.setInt(10, f.getId());
            int filas = ps.executeUpdate();
            return filas > 0;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM Funcionario WHERE id_funcionario = ?";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int filas = ps.executeUpdate();
            return filas > 0;
        }
    }
}
