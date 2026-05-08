package com.duoc.bandas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.duoc.bandas.model.Album;
import com.duoc.bandas.service.AlbumService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("api/v1/albums")
public class AlbumController {
    @Autowired
    private AlbumService albumService;

    @PostMapping()
    public Album postAlbum(@RequestBody Album album) {       
        return albumService.crearAlbum(album);
    }
    
}
