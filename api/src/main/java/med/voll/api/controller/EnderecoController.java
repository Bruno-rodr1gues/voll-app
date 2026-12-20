package med.voll.api.controller;

import med.voll.api.dto.EnderecoDTO;
import med.voll.api.entity.Endereco;
import med.voll.api.service.EnderecoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/enderecos")
public class EnderecoController {

    @Autowired
    private EnderecoService enderecoService;

    @PostMapping("/cadastrar")
    public ResponseEntity<Endereco> cadastrarEndereco(EnderecoDTO endereco) {
        Endereco enderecoSalvo = enderecoService.salvarEndereco(endereco);
        return ResponseEntity.ok(enderecoSalvo);
    }
}
