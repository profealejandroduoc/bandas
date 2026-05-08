package com.duoc.bandas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.duoc.bandas.model.Banda;
import com.duoc.bandas.service.BandaService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
@RequestMapping("api/v1/bandas")
public class BandaController {
    @Autowired
    private BandaService bandaService;


    @PostMapping()
    public Banda postBanda(@RequestBody Banda banda) {
        return bandaService.crear(banda);
    }
    

    @GetMapping()
    public List<Banda> getBandas() {
        return bandaService.listar();
    }
    
    @PutMapping("{id}")
    public Banda putBanda(@PathVariable Long id, @RequestBody Banda banda) {
        return bandaService.modificar(id,banda);
    }

    @DeleteMapping("{id}")
    public void deleteBanda (@PathVariable Long id) {
        bandaService.eliminar(id);
    }
}
