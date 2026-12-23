package med.voll.api.controller;

import jakarta.validation.Valid;
import med.voll.api.dto.ListaPacienteDTO;
import med.voll.api.dto.PacienteDTO;
import med.voll.api.entity.Paciente;
import med.voll.api.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;

    @GetMapping("/{id}")
    public ResponseEntity<Paciente> buscarPorId(@PathVariable Long id) {
        Optional<Paciente> paciente = pacienteService.buscarPacientePorId(id);
        return paciente.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/cadastrar")
    public ResponseEntity<Paciente> cadastrar(@RequestBody @Valid PacienteDTO pacienteDTO) {
        Paciente paciente = pacienteService.cadastrarPaciente(pacienteDTO);
        return new ResponseEntity<>(paciente, HttpStatus.CREATED);
    }

    @PutMapping("/editar/{id}")
    public ResponseEntity<Paciente> editar(@RequestBody @Valid PacienteDTO pacienteDTO) {
        Paciente paciente = pacienteService.editarPaciente(pacienteDTO);
        return new ResponseEntity<>(paciente, HttpStatus.CREATED);
    }

    @GetMapping("/listar")
    public ResponseEntity<Page<ListaPacienteDTO>> listarTodos(@RequestParam(defaultValue = "0") int pageNumber, @RequestParam(defaultValue = "10") int pageSize) {
        Page<ListaPacienteDTO> pacientes = pacienteService.listarTodosPacientes(pageNumber, pageSize);
        return ResponseEntity.ok(pacientes);
    }

    @DeleteMapping("/inativar/{id}")
    public ResponseEntity<Void> inativar(@PathVariable Long id) {
        pacienteService.inativarPaciente(id);
        return ResponseEntity.noContent().build();
    }
}
