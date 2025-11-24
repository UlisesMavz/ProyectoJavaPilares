import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class ProyectoFinal extends JFrame {
    private JTextField txtnoEmpleado;
    private JTextField txtNombre;
    private JTextField txtDomicilio;
    private JTextField txtTelefono;
    private JTextField txtEmail;
    private JTextField txtFecha;
    private JTextField txtGenero;
    private JButton btnGuardar;
    private JButton btnEliminar;
    private JButton btnModificar;
    private JButton btnLimpiar;
    private JButton btnBuscar;
    private JPanel Panel;
    Connection conexion;
    PreparedStatement ps;//
    ResultSet rs;

    public ProyectoFinal() {
        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                conectar();
            }
        });
        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    guardar();
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
    }

    //con click derecho opcion create Listener, elegir "action liesten
    public void conectar() {
        try {
            conexion = DriverManager.getConnection("jdbc:mysql://localhost:3306/empresa", "root", "");
            System.out.println("Conectado");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    //Boton guardaar
    //Metodo para verificar si el numero de Empleado ya existe
    public boolean existeEmpleado(int idempleado) throws SQLException{
        conectar();
        String consulta = "SELECT COUNT(*) FROM empleados WHERE Id_empleado = ?";
        ps = conexion.prepareStatement(consulta);
        ps.setInt(1, idempleado);
        rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getInt(1)> 0;
        }
        return false;
    }

    //Metodo Guardar
    public void guardar() throws SQLException { //void no regresa ningun valor, solo sirve para algo
        int idEmpleado = Integer.parseInt(txtnoEmpleado.getText());

        if (existeEmpleado(idEmpleado)) {
            JOptionPane.showMessageDialog(null, "El numero de empleado ya existe. Introduzca un numero de empleado diferente.");
            return;
        }
        conectar();
        ps = conexion.prepareStatement("INSERT INTO empleados(Numero_empleado,Nombre, Domicilio, Telefono, Email, Fecha_nacimiento, Genero) VALUES(?,?,?,?,?,?,?)");
        ps.setInt(1,Integer.parseInt(txtnoEmpleado.getText()));
        ps.setString(2,txtNombre.getText());
        ps.setString(3,txtDomicilio.getText());
        ps.setString(4,txtTelefono.getText());
        ps.setString(5,txtEmail.getText());
        ps.setString(6,txtFecha.getText());
        ps.setString(7,txtGenero.getText());
        //setInt cuando guarda un dato entero
        //ps se maneja como objeto
        //Para ejecutar
        ps.executeUpdate();//porque es el primero
        JOptionPane.showMessageDialog(null,"Datos guardados correctamente");
    }
    public static void main(String[] args) {
        ProyectoFinal ventana = new ProyectoFinal();
        ventana.setContentPane(new ProyectoFinal().Panel);
        ventana.setVisible(true);
        ventana.pack();
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
    }
}
