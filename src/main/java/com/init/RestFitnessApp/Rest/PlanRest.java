package com.init.RestFitnessApp.Rest;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.init.RestFitnessApp.entity.Planes;
import com.init.RestFitnessApp.service.PlanService; // Usamos el Service

@RestController
@RequestMapping("/api/planes")
public class PlanRest {

    @Autowired
    private PlanService planService; // Inyectamos Service, no Repository

    @GetMapping
    public ResponseEntity<List<Planes>> listar() {
        return ResponseEntity.ok(planService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Planes> buscar(@PathVariable Long id) {
        Optional<Planes> plan = planService.buscarPorId(id);
        return plan.map(ResponseEntity::ok)
                   .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Planes> crear(@RequestBody Planes planes) {
        // La lógica de setIdPlan(null) ahora está encapsulada en el service
        Planes nuevo = planService.guardar(planes);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Planes> editar(@PathVariable Long id, @RequestBody Planes planDetalle) {
        Planes planEditado = planService.actualizar(id, planDetalle);
        if (planEditado != null) {
            return ResponseEntity.ok(planEditado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (planService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}