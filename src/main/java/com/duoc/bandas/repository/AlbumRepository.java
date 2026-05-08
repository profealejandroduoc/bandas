package com.duoc.bandas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.duoc.bandas.model.Album;

public interface AlbumRepository extends JpaRepository<Album,Long>{
    
}
