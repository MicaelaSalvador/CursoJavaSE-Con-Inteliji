package gm.zona_fit.servicio;

import gm.zona_fit.modelo.Cliente;

import java.util.List;
import java.util.Optional;

public interface IClienteServicio {
    public List<Cliente> ListarCliente();

    public Cliente buscarClientePorId(Integer idCliente);

    Optional<Cliente> buscarClientePorMembresia(Integer membresia);

    boolean existeMembresia(Integer membresia);

    boolean existeMembresiaEnOtroCliente(Integer membresia, Integer idCliente);


    public void guardarCliente(Cliente cliente);

    public void eliminarCliente(Cliente cliente);

}
