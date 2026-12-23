package med.voll.api.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import med.voll.api.dto.ListaMedicoDTO;
import med.voll.api.dto.MedicoDTO;
import med.voll.api.entity.Endereco;
import med.voll.api.entity.Medico;
import med.voll.api.exception.DiffException;
import med.voll.api.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class MedicoService {

    @Autowired
    private MedicoRepository medicoRepository;


    @Autowired
    private EnderecoService enderecoService;

    public Medico cadastrarMedico(MedicoDTO medicoDTO) {
        final var objectMapper = new ObjectMapper();
        medicoDTO.setAtivo(true);
        Endereco endereco = enderecoService.salvarEndereco(medicoDTO.getEndereco());
        Medico medico = objectMapper.convertValue(medicoDTO, Medico.class);
        medico.setEndereco(endereco);

        return medicoRepository.save(medico);
    }

    public Optional<Medico> buscarMedicoPorId(Long id) {
        return medicoRepository.findById(id);
    }

    public Medico editarMedico(MedicoDTO medicoDTO) {
        final var objectMapper = new ObjectMapper();
        Medico medico1 = buscarMedicoPorId(medicoDTO.getId()).orElseThrow(() -> new RuntimeException("Médico não encontrado"));

        if (!Objects.equals(medicoDTO.getEmail(), medico1.getEmail())) throw new DiffException("Não é possível alterar o email do médico");
        if (!Objects.equals(medicoDTO.getCrm(), medico1.getCrm())) throw new DiffException("Não é possível alterar o CRM do médico");
        if (!Objects.equals(medicoDTO.getEspecialidade(), medico1.getEspecialidade())) throw new DiffException("Não é possível alterar a especialidade do médico");

        medico1.setNome(medicoDTO.getNome());
        medico1.setTelefone(medicoDTO.getTelefone());
        medico1.setAtivo(medicoDTO.getAtivo());
        Medico medico = objectMapper.convertValue(medicoDTO, Medico.class);
        Endereco endereco = enderecoService.editarEndereco(medicoDTO.getEndereco());
        medico.setEndereco(endereco);

        return medicoRepository.saveAndFlush(medico);
    }

    public Page<ListaMedicoDTO> listarTodosMedicos(int pageNumber, int pageSize) {
        Page<Medico> all = medicoRepository.findAll(PageRequest.of(pageNumber, pageSize));

        return all.map(medico -> {
            ListaMedicoDTO listaMedicoDTO = new ListaMedicoDTO();
            listaMedicoDTO.setId(medico.getId());
            listaMedicoDTO.setNome(medico.getNome());
            listaMedicoDTO.setEmail(medico.getEmail());
            listaMedicoDTO.setCrm(medico.getCrm());
            listaMedicoDTO.setEspecialidade(medico.getEspecialidade());
            return listaMedicoDTO;
        });
    }

    public void inativarMedico(Long id) {
        Optional<Medico> medico = buscarMedicoPorId(id);
        if (medico.isPresent()) {
            medico.get().setAtivo(false);
            medicoRepository.save(medico.get());
        } else {
            throw new RuntimeException("Médico não encontrado");
        }
    }
}
