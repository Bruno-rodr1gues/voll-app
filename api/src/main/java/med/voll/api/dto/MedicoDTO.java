package med.voll.api.dto;

import lombok.Data;
import med.voll.api.enums.Especialidade;

@Data
public class MedicoDTO {
    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private String crm;
    private Especialidade especialidade;
    private EnderecoDTO endereco;
    private Boolean ativo;
}
