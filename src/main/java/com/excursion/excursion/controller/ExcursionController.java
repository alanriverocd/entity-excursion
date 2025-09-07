package com.excursion.excursion.controller;

import com.excursion.excursion.model.Excursion;
import com.excursion.excursion.model.ApiResponse;
import com.excursion.excursion.service.ExcursionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/excursiones")
public class ExcursionController {

    @Autowired
    private ExcursionService service;

    @GetMapping
    public ApiResponse<List<Excursion>> listar() {
        List<Excursion> lista = service.listar();
        return new ApiResponse<>(200, "OK", null, lista);
    }

    @GetMapping("/{id}")
    public ApiResponse<Excursion> obtener(@PathVariable Long id) {
        Excursion e = service.obtener(id);
        return new ApiResponse<>(200, "OK", null, e);
    }

    @PostMapping
    public ApiResponse<Void> guardar(@RequestBody Excursion e) {
        service.guardar(e);
        return new ApiResponse<>(201, "Excursión guardada", null, null);
    }

    @PutMapping("/{id}")
    public ApiResponse<Void> actualizar(@PathVariable Long id, @RequestBody Excursion e) {
        e.setIdExcursion(id);
        service.actualizar(e);
        return new ApiResponse<>(200, "Excursión actualizada", null, null);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return new ApiResponse<>(200, "Excursión eliminada", null, null);
    }
}