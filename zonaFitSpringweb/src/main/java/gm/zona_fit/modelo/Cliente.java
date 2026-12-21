package gm.zona_fit.modelo;

import jakarta.persistence.*;
import lombok.*;

@Entity // Se le conoce como JPA
@Table(
        name = "cliente",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_cliente_membresia",
                columnNames = "membresia"
        )
)
@Data //  con esta anotación generamos los atributos  get y set de cada atributo
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nombre;
    private String apellido;
    private Integer membresia;

}
