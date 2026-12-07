package zona_fit.datos;

import zona_fit.dominio.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import static zona_fit.conexion.Conexion.getConexion;

public class ClienteDAO implements IClienteDAO {
    @Override
    public List<Cliente> listarCliente() {
        List<Cliente> clientes = new ArrayList<>();
        PreparedStatement ps;
        ResultSet rs;
        Connection con = getConexion();
        var sql = "SELECT * FROM cliente ORDER BY id";
        try {
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                var cliente = new Cliente();
                cliente.setId(rs.getInt("id"));
                cliente.setNombre(rs.getString("nombre"));
                cliente.setApellido(rs.getNString("apellido"));
                cliente.setMembresia(rs.getInt("membresia"));
                clientes.add(cliente);
            }

        } catch (Exception e) {
            System.out.println("Error al listar clientes" + e.getMessage());
        } finally {
            try {
                con.close();
            } catch (Exception e) {
                System.out.println("Error al cerra la conexión" + e.getMessage());
            }
        }
        return clientes;
    }

    @Override
    public boolean buscarClientePorId(Cliente cliente) {
//        var sql = "SELECT * FROM cliente WHERE id = ?";
//        try (Connection con = getConexion()) {
//            if (con == null) {
//                System.out.println("No se pudo buscar el cliente: no hay conexión a la base de datos");
//                return false;
//            }
//            try (PreparedStatement ps = con.prepareStatement(sql)) {
//                ps.setInt(1, cliente.getId());
//                try (ResultSet rs = ps.executeQuery()) {
//                    if (rs.next()) {
//                        cliente.setNombre(rs.getString("nombre"));
//                        cliente.setApellido(rs.getString("apellido"));
//                        cliente.setMembresia(rs.getInt("membresia"));
//                        return true;
//                    }
//                }
//            }
//        } catch (Exception e) {
//            System.out.println("Error al recuperar cliente por id: " + e.getMessage());
//        }
//        return false;
        PreparedStatement ps;
        ResultSet rs;
        Connection con = getConexion();
        var sql = "SELECT * FROM cliente WHERE id = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, cliente.getId());
            rs = ps.executeQuery();
            if (rs.next()) {
                cliente.setNombre(rs.getString("nombre"));
                cliente.setApellido(rs.getString("apellido"));
                cliente.setMembresia(rs.getInt("membresia"));
                return true;
            }
        } catch (Exception e) {
            System.out.println("Error al recuperar cliente por id: " + e.getMessage());
        } finally {
            try {
                con.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
        }
        return false;
    }

    @Override
    public boolean agregarCliente(Cliente cliente) {
        PreparedStatement ps;
        Connection con = getConexion();
        String sql = "INSERT INTO cliente(nombre, apellido, membresia) " + " VALUES(?, ?, ?)";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellido());
            ps.setInt(3, cliente.getMembresia());
            ps.execute();
            return true;
        } catch (Exception e) {
            System.out.println("Error al agregar cliente " + e.getMessage());
        } finally {
            try {
                con.close();
            } catch (Exception e) {
                System.out.println("Error al cerra conexión" + e.getMessage());
            }
        }
        return false;
    }

    @Override
    public boolean modificarCliente(Cliente cliente) {
        PreparedStatement ps;
        Connection con = getConexion();
        var sql = "UPDATE cliente SET nombre =?, apellido =?,membresia =?" + " WHERE id =? ";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellido());
            ps.setInt(3, cliente.getMembresia());
            ps.setInt(4, cliente.getId());
            ps.execute();
            return true;
        } catch (Exception e) {
            System.out.println("Error al actualizar el cliente" + e.getMessage());
        } finally {
            try {
                con.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar la conexión" + e.getMessage());
            }
        }
        return false;
    }

    @Override
    public boolean eliminarCliente(Cliente cliente) {
        PreparedStatement ps;
        Connection con = getConexion();
        var sql = "DELETE FROM cliente WHERE id =?";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, cliente.getId());
            ps.execute();
            return true;
        } catch (Exception e) {
            System.out.println("Error al eliminar cliente" + e.getMessage());
        } finally {
            try {
                con.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar la conexión " + e.getMessage());
            }
        }
        return false;
    }

    // Método main  donde  mostramos  la lista de  clientes fit
//    public static void main(String[] args) {
//        IClienteDAO clienteDao = new ClienteDAO();
//
////        // Buscar por Id
////        var cliente1 = new Cliente(2);
////        System.out.println("Cliente antes de la busqueda" + cliente1);
////        var encontrado = clienteDao.buscarClientePorId(cliente1);
////        if (encontrado)
////            System.out.println("Cliente encontrado " + cliente1);
////        else
////            System.out.println("No se encontró cliente" + cliente1);
//
////        //Agregar nuevo cliente
////        var nuevoCliente = new Cliente("Daniel", "Ortiz", 300);
////        var agregar = clienteDao.agregarCliente(nuevoCliente);
////        if (agregar)
////            System.out.println("Cliente agregado : " + nuevoCliente);
////        else
////            System.out.println("No se agregó el cliente " + nuevoCliente);
//
////        // Modificar un registro
////        var modificarCliente = new Cliente(5, "Carlos Daniel", "Ortiz", 300);
////        var modificado = clienteDao.modificarCliente(modificarCliente);
////        if (modificado)
////            System.out.println("Cliente actualizado" + modificarCliente);
////        else
////            System.out.println("No se actualizó el cliente" + modificarCliente);
//
////        // Eliminar cliente
////        var clienteEliminar = new Cliente(5);
////        var eliminado = clienteDao.eliminarCliente(clienteEliminar);
////        if (eliminado)
////            System.out.println("Cliente eliminado" + clienteEliminar);
////        else
////            System.out.println("No se pudo eliminar el cliente" + clienteEliminar);
//
////        // Listar clientes
////        System.out.println("*** Listar Clientes ***");
////        var clientes = clienteDao.listarCliente();
////        clientes.forEach(System.out::println);
//    }
}
