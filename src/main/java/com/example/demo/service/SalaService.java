
package com.example.demo.service;

import com.example.demo.domain.Sala;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.HashMap;
import java.util.Map;

@Service
public class SalaService {

    private List<Sala> salas = new ArrayList<>();
    private Long contadorId = 1L;

    public List<Sala> findAll() {
        return salas;
    }

    public Optional<Sala> findById(Long id) {
        return salas.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst();
    }

    public void create(Sala sala) {
        sala.setId(contadorId++);
        salas.add(sala);
    }

    public void update(Long id, Sala salaActualizada) {
        Optional<Sala> salaOpt = findById(id);
        if (salaOpt.isPresent()) {
            Sala sala = salaOpt.get();
            sala.setNombre(salaActualizada.getNombre());
            sala.setCapacidad(salaActualizada.getCapacidad());
        }
    }
    public Map<Long, String> getIdNombreMap() {
        Map<Long, String> map = new HashMap<>();
        for (Sala s : salas) {
            map.put(s.getId(), s.getNombre());
    }
    return map;
    }

    public void delete(Long id) {
        salas.removeIf(s -> s.getId().equals(id));
    }
}
