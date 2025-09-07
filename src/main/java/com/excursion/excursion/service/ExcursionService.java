package com.excursion.excursion.service;

import com.excursion.excursion.model.Excursion;
import com.excursion.excursion.repository.ExcursionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExcursionService {

    @Autowired
    private ExcursionRepository repo;

    public List<Excursion> listar() {
        return repo.findAll();
    }

    public Excursion obtener(Long id) {
        return repo.findById(id);
    }

    public void guardar(Excursion e) {
        repo.save(e);
    }

    public void actualizar(Excursion e) {
        repo.update(e);
    }

    public void eliminar(Long id) {
        repo.delete(id);
    }
}