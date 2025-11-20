package com.Songs.SongsList.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Songs.SongsList.entity.Song;

public interface SongRepository extends JpaRepository<Song,Long>{

}
