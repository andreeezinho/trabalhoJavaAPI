package app.Controllers.Tarefa;

import java.util.List;

import jakarta.transaction.Transactional;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import app.Repositories.Tarefa.TarefaRepository;
import app.Models.Tarefa.Tarefa;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {
    private TarefaRepository tarefaRepository;

    public TarefaController(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    @GetMapping
    public List<?> index(){
        return this.tarefaRepository.findAll();
    }

    @GetMapping(path = {"/{id}"})
    public ResponseEntity<?> findById(@PathVariable Long id){
        return this.tarefaRepository
                .findById(id)
                .map(record -> ResponseEntity.ok().body(record))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Transactional
    public Tarefa create(@RequestBody Tarefa tarefa){
        return this.tarefaRepository.save(tarefa);
    }

    @PutMapping(value = "/{id}")
    @Transactional
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Tarefa tarefa){
        return this.tarefaRepository
                .findById(id)
                .map(record -> {
                    record.setNome(tarefa.getNome());
                    record.setData_entrega(tarefa.getData_entrega());
                    record.setResponsavel(tarefa.getResponsavel());

                    Tarefa update = this.tarefaRepository.save(record);
                    return ResponseEntity.ok().body(update);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping(path = "/{id}")
    @Transactional
    public ResponseEntity<?> delete(@PathVariable Long id){
        return this.tarefaRepository
                .findById(id)
                .map(record -> {
                    this.tarefaRepository.delete(record);
                    return ResponseEntity.ok().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

}
