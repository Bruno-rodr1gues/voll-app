package med.voll.api.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class EnderecoDTO {
    private Long id;

    @NotNull(message = "O campo logradouro é obrigatório")
    private String logradouro;

    @NotNull(message = "O campo numero é obrigatório")
    private String numero;

    @NotNull(message = "O campo complemento é obrigatório")
    private String complemento;

    @NotNull(message = "O campo bairro é obrigatório")
    private String bairro;

    @NotNull(message = "O campo cidade é obrigatório")
    private String cidade;

    @NotNull(message = "O campo uf é obrigatório")
    private String uf;

    @NotNull(message = "O campo cep é obrigatório")
    @Pattern(regexp = "\\d{8}")
    private String cep;
}
