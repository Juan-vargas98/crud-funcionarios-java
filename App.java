import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

public class App {
    public static void main(String[] args) {
        FuncionarioDAO dao = new FuncionarioDAO();

        try {
            System.out.println("=== LISTADO INICIAL ===");
            listar(dao);

            // 1) Insertar (CREATE)
            System.out.println("\n=== INSERTAR NUEVO FUNCIONARIO ===");
            Funcionario nuevo = new Funcionario(
                    1,                          // id_tipo (ej: CC)
                    "200555666",                // numero id
                    "Carlos",                   // nombres
                    "Gomez",                    // apellidos
                    1,                          // id_estado (ej: Soltero)
                    "M",                        // sexo
                    "Calle 99 #12-34",          // direccion
                    "3101234567",               // telefono
                    Date.valueOf("1992-03-12")  // fecha nacimiento
            );
            int nuevoId = dao.insertar(nuevo);
            System.out.println("Insertado con id = " + nuevoId);
            listar(dao);

            // 2) Actualizar (UPDATE)
            System.out.println("\n=== ACTUALIZAR FUNCIONARIO ===");
            if (nuevoId > 0) {
                Funcionario fActualizar = new Funcionario(nuevoId, 1, "200555666", "Carlos Andres", "Gomez", 2, "M", "Calle 99 #12-34", "3109998888", Date.valueOf("1992-03-12"));
                boolean okUpdate = dao.actualizar(fActualizar);
                System.out.println("Actualizado? " + okUpdate);
            }
            listar(dao);

            // 3) Eliminar (DELETE)
            System.out.println("\n=== ELIMINAR FUNCIONARIO ===");
            if (nuevoId > 0) {
                boolean okDelete = dao.eliminar(nuevoId);
                System.out.println("Eliminado? " + okDelete);
            }
            listar(dao);

        } catch (SQLException ex) {
            System.err.println("Error en operaciones: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private static void listar(FuncionarioDAO dao) throws SQLException {
        List<Funcionario> lista = dao.listarTodos();
        lista.forEach(System.out::println);
    }
}