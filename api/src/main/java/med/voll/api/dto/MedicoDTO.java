package med.voll.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import med.voll.api.enums.Especialidade;

@Data
public class MedicoDTO {
    private Long id;

    @NotNull(message = "O campo nome é obrigatório")
    private String nome;

    @NotNull(message = "O campo email é obrigatório")
    @Email
    private String email;

    @NotNull(message = "O campo telefone é obrigatório")
    private String telefone;

    @NotNull(message = "O campo crm é obrigatório")
    @Pattern(regexp = "\\d{4,6}")
    private String crm;

    @NotNull(message = "O campo especialidade é obrigatório")
    private Especialidade especialidade;

    @NotNull(message = "O campo endereco é obrigatório")
    @Valid
    private EnderecoDTO endereco;

    private Boolean ativo;
}
