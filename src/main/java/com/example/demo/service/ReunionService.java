
package com.example.demo.service;

import com.example.demo.domain.Reunion;
import com.example.demo.domain.Sala;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ReunionService {

    private List<Reunion> reuniones = new ArrayList<>();
    private Long contadorId = 1L;

    private final SalaService salaService;

    public ReunionService(SalaService salaService) {
        this.salaService = salaService;
    }

    public List<Reunion> findAll() {
        return reuniones;
    }
    
    public void create(Reunion reunion) {

        Optional<Sala> sala = salaService.findById(reunion.getSalaId());
        if (sala.isEmpty()) {
            throw new RuntimeException("La sala seleccionada no existe");
        }

        reunion.setId(contadorId++);
        reuniones.add(reunion);
    }
}
