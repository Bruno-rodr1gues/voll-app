package med.voll.api.dto;

import lombok.Data;
import med.voll.api.enums.Especialidade;

@Data
public class ListaPacienteDTO {

    private Long id;
    private String nome;
    private String telefone;
}
