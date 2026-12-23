package med.voll.api.controller;

import jakarta.validation.Valid;
import med.voll.api.dto.ListaMedicoDTO;
import med.voll.api.dto.MedicoDTO;
import med.voll.api.entity.Medico;
import med.voll.api.service.MedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/medicos")
public class MedicoController {

    @Autowired
    private MedicoService medicoService;

    @GetMapping("/{id}")
    public ResponseEntity<Medico> buscarPorId(@PathVariable Long id) {
        Optional<Medico> medico = medicoService.buscarMedicoPorId(id);
        return medico.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/cadastrar")
    public ResponseEntity<Medico> cadastrar(@RequestBody @Valid MedicoDTO medicoDTO) {
        Medico medico = medicoService.cadastrarMedico(medicoDTO);
        return new ResponseEntity<>(medico, HttpStatus.CREATED);
    }

    @PutMapping("/editar/{id}")
    public ResponseEntity<Medico> editar(@RequestBody @Valid MedicoDTO medicoDTO) {
        Medico medico = medicoService.editarMedico(medicoDTO);
        return new ResponseEntity<>(medico, HttpStatus.CREATED);
    }

    @GetMapping("/listar")
    public ResponseEntity<Page<ListaMedicoDTO>> listarTodos(@RequestParam (defaultValue = "0") int pageNumber, @RequestParam (defaultValue = "10") int pageSize) {
        Page<ListaMedicoDTO> medicos = medicoService.listarTodosMedicos(pageNumber, pageSize);
        return ResponseEntity.ok(medicos);
    }

    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        Optional<Medico> medico = medicoService.buscarMedicoPorId(id);
        if (medico.isPresent()) {
            medicoService.excluirMedico(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
