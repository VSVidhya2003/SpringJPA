package com.Songs.SongsList.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Songs.SongsList.entity.Song;
import com.Songs.SongsList.service.SongService;

@RestController
@RequestMapping("/songs")
public class SongController {
	@Autowired
	private SongService songService;
	
	@GetMapping
	public Page<Song> listsongs(@RequestParam(defaultValue = "0")int page,@RequestParam(defaultValue = "5")int size){
		return songService.getSongs(page,size);
	}
	@PostMapping
	public Song addSong(@RequestBody Song song) {
	    return songService.saveSong(song);
	}

	

}
