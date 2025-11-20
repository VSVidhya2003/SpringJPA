package com.Songs.SongsList.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.Songs.SongsList.entity.Song;
import com.Songs.SongsList.repo.SongRepository;

@Service
public class SongService {

    @Autowired
    private SongRepository songRepo;

    public Page<Song> getSongs(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("title").ascending());
        return songRepo.findAll(pageable);
    }
    public Song saveSong(Song song) {
        return songRepo.save(song);
    }

}
