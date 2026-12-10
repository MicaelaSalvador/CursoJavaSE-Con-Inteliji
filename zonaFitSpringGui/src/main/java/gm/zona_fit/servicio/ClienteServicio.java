package gm.zona_fit.servicio;

import gm.zona_fit.excepcion.MembresiaDuplicadaException;
import gm.zona_fit.modelo.Cliente;
import gm.zona_fit.repositorio.ClienteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteServicio implements IClienteServicio {
    @Autowired
    private ClienteRepositorio clienteRepositorio;

    @Override
    public List<Cliente> ListarCliente() {
        List<Cliente> clientes = clienteRepositorio.findAll();
        return clientes;
    }

    @Override
    public Cliente buscarClientePorId(Integer idCliente) {
        Cliente cliente = clienteRepositorio.findById(idCliente).orElse(null);
        return cliente;
    }

    @Override
    public Optional<Cliente> buscarClientePorMembresia(Integer membresia) {
        return clienteRepositorio.findByMembresia(membresia);
    }

    @Override
    public boolean existeMembresia(Integer membresia) {
        return clienteRepositorio.existsByMembresia(membresia);
    }


    @Override
    public boolean existeMembresiaEnOtroCliente(Integer membresia, Integer idCliente) {
        return clienteRepositorio.existsByMembresiaAndIdNot(membresia, idCliente);
    }

    @Override
    public void guardarCliente(Cliente cliente) {
        try {
            clienteRepositorio.save(cliente);
        } catch (DataIntegrityViolationException e) {
            // Red de seguridad: si por alguna razón la  validación previa se saltó
            throw  new MembresiaDuplicadaException(" La membresía " + cliente.getMembresia() + "ya existe en la base de datos .");
        }

    }

    @Override
    public void eliminarCliente(Cliente cliente) {
        clienteRepositorio.delete(cliente);
    }


}





