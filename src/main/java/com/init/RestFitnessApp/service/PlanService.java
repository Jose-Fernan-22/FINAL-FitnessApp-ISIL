package com.init.RestFitnessApp.service;


import com.init.RestFitnessApp.entity.Planes;
import com.init.RestFitnessApp.repository.PlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlanService {

    @Autowired
    private PlanRepository planRepository;

    // Listar todos
    public List<Planes> listarTodos() {
        return planRepository.findAll();
    }

    // Buscar por ID
    public Optional<Planes> buscarPorId(Long id) {
        return planRepository.findById(id);
    }

    public Planes guardar(Planes planes) {
        // Buena práctica defensiva confirmada: forzamos creación
        planes.setIdPlan(null); 
        return planRepository.save(planes);
    }

 // MEJORA EN ACTUALIZAR
    public Planes actualizar(Long id, Planes planDetalle) {
        Optional<Planes> planOptional = planRepository.findById(id);
        if (planOptional.isPresent()) {
            Planes planDb = planOptional.get();
            planDb.setNombrePlan(planDetalle.getNombrePlan());
            planDb.setCategoria(planDetalle.getCategoria());
            planDb.setDuracionMeses(planDetalle.getDuracionMeses());
            planDb.setEntrenamientosPorMes(planDetalle.getEntrenamientosPorMes());
            planDb.setPrecio(planDetalle.getPrecio());
            planDb.setMaxFaltasPermitidas(planDetalle.getMaxFaltasPermitidas());
            return planRepository.save(planDb);
        }
        return null;
    }

    // Eliminar
    public boolean eliminar(Long id) {
        if (planRepository.existsById(id)) {
            planRepository.deleteById(id);
            return true;
        }
        return false;
    }
}