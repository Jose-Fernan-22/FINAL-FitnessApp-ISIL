package com.init.RestFitnessApp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.init.RestFitnessApp.entity.Planes;


@Repository
public interface PlanRepository extends JpaRepository<Planes, Long>{
	List<Planes> findByNombrePlan(String nombre);
	List<Planes> findByCategoria(String categoria);
}

