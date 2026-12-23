package med.voll.api.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import med.voll.api.dto.ListaPacienteDTO;
import med.voll.api.dto.PacienteDTO;
import med.voll.api.entity.Endereco;
import med.voll.api.entity.Paciente;
import med.voll.api.exception.DiffException;
import med.voll.api.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;


    @Autowired
    private EnderecoService enderecoService;

    public Paciente cadastrarPaciente(PacienteDTO pacienteDTO) {
        final var objectMapper = new ObjectMapper();
        pacienteDTO.setAtivo(true);
        Endereco endereco = enderecoService.salvarEndereco(pacienteDTO.getEndereco());
        Paciente paciente = objectMapper.convertValue(pacienteDTO, Paciente.class);
        paciente.setEndereco(endereco);

        return pacienteRepository.save(paciente);
    }

    public Optional<Paciente> buscarPacientePorId(Long id) {
        return pacienteRepository.findById(id);
    }

    public Paciente editarPaciente(PacienteDTO pacienteDTO) {
        final var objectMapper = new ObjectMapper();
        Paciente paciente1 = buscarPacientePorId(pacienteDTO.getId()).orElseThrow(() -> new RuntimeException("Paciente não encontrado"));

        if (!Objects.equals(pacienteDTO.getCpf(), paciente1.getCpf())) throw new DiffException("Não é possível alterar o CPF do paciente");
        if (!Objects.equals(pacienteDTO.getEmail(), paciente1.getEmail())) throw new DiffException("Não é possível alterar o email do paciente");

        paciente1.setNome(pacienteDTO.getNome());
        paciente1.setTelefone(pacienteDTO.getTelefone());
        paciente1.setAtivo(pacienteDTO.getAtivo());
        Paciente paciente = objectMapper.convertValue(pacienteDTO, Paciente.class);
        Endereco endereco = enderecoService.editarEndereco(pacienteDTO.getEndereco());
        paciente.setEndereco(endereco);

        return pacienteRepository.saveAndFlush(paciente);
    }

    public Page<ListaPacienteDTO> listarTodosPacientes(int pageNumber, int pageSize) {
        Page<Paciente> all = pacienteRepository.findAll(PageRequest.of(pageNumber, pageSize));

        return all.map(paciente -> {
            ListaPacienteDTO listaPacienteDTO = new ListaPacienteDTO();
            listaPacienteDTO.setId(paciente.getId());
            listaPacienteDTO.setNome(paciente.getNome());
            return listaPacienteDTO;
        });
    }

    public void inativarPaciente(Long id) {
        Optional<Paciente> paciente = buscarPacientePorId(id);
        if (paciente.isPresent()) {
            paciente.get().setAtivo(false);
            pacienteRepository.save(paciente.get());
        } else {
            throw new RuntimeException("Paciente não encontrado");
        }
    }
}
