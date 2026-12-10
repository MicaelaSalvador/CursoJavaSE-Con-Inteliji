package gm.zona_fit.repositorio;

import gm.zona_fit.modelo.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClienteRepositorio extends JpaRepository<Cliente, Integer> {

    Optional<Cliente> findByMembresia(Integer membresia);

    boolean existsByMembresiaAndIdNot(Integer membresia, Integer idCliente);

    boolean existsByMembresia(Integer membresia);

}
