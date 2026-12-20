package med.voll.api.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "medicos")
@Data
public class Medico {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String nome;

    private String email;

    private String telefone;

    private String crm;

    private String especialidade;

    @OneToOne
    @JoinColumn(name = "endereco_id")
    private Endereco endereco;

    private Boolean ativo;
}
