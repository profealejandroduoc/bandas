package com.duoc.bandas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.duoc.bandas.model.Banda;
import com.duoc.bandas.repository.BandaRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class BandaService {
    @Autowired
    private BandaRepository bandaRepository;

    public Banda crear(Banda banda) {
        return bandaRepository.save(banda);
        
    }

    public List<Banda> listar() {
        return bandaRepository.findAll();
    }

    public Banda modificar(Long id, Banda banda) {
        Banda existente=bandaRepository.findById(id).orElse(null);
        if (existente!=null){
            existente.setNombre(banda.getNombre());
            existente.setPais(banda.getPais());
            return bandaRepository.save(existente);
            
        }
        return null;
    }

    public void eliminar(Long id) {
        bandaRepository.deleteById(id);
       
    }
    
}
