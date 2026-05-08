package com.duoc.bandas.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.duoc.bandas.model.Album;
import com.duoc.bandas.repository.AlbumRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class AlbumService {
    @Autowired
    private AlbumRepository albumRepository;

    public Album crearAlbum(Album album){
        return albumRepository.save(album);
    }
}
