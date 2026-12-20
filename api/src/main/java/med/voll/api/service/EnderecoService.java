package med.voll.api.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import med.voll.api.dto.EnderecoDTO;
import med.voll.api.entity.Endereco;
import med.voll.api.repository.EnderecoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EnderecoService {

    @Autowired
    private EnderecoRepository enderecoRepository;

    public Endereco salvarEndereco(EnderecoDTO enderecoDTO) {
        ObjectMapper objectMapper = new ObjectMapper();
        Endereco endereco = objectMapper.convertValue(enderecoDTO, Endereco.class);
        return enderecoRepository.save(endereco);
    }

    public Endereco editarEndereco(EnderecoDTO enderecoDTO) {
        ObjectMapper objectMapper = new ObjectMapper();
        Endereco endereco = objectMapper.convertValue(enderecoDTO, Endereco.class);
        return enderecoRepository.saveAndFlush(endereco);
    }
}
