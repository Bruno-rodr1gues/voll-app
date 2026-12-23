package med.voll.api.dto;

import lombok.Data;
import med.voll.api.enums.Especialidade;

@Data
public class ListaMedicoDTO {

    private Long id;
    private String nome;
    private String email;
    private String crm;
    private Especialidade especialidade;
}
