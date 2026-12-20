package med.voll.api.dto;

import lombok.Data;

@Data
public class MedicoDTO {
    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private String crm;
    private String especialidade;
    private EnderecoDTO endereco;
    private Boolean ativo;
}
