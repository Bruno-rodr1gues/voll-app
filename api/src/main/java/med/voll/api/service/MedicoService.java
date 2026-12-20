package med.voll.api.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import med.voll.api.dto.MedicoDTO;
import med.voll.api.entity.Endereco;
import med.voll.api.entity.Medico;
import med.voll.api.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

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

        if (medico1 != null) {
            medico1.setNome(medicoDTO.getNome());
            medico1.setAtivo(medicoDTO.getAtivo());
            Medico medico = objectMapper.convertValue(medicoDTO, Medico.class);
            Endereco endereco = enderecoService.editarEndereco(medicoDTO.getEndereco());
            medico.setEndereco(endereco);

            return medicoRepository.saveAndFlush(medico);
        } else {
            return null;
        }
    }

    public Iterable<Medico> listarTodosMedicos() {
        List<Medico> all = medicoRepository.findAll();
        all.sort(Comparator.comparing(Medico::getNome, String.CASE_INSENSITIVE_ORDER));
        return all;
    }

    public void excluirMedico(Long id) {
        medicoRepository.deleteById(id);
    }
}
