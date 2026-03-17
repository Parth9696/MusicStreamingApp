package hcl.springboot.musicstream.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import hcl.springboot.musicstream.model.Playlist;

import hcl.springboot.musicstream.services.Services;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/music/platform/v1/playlists")
public class PlaylistController {
	
	private final Services serv;
	
	@PostMapping("/tracks")
	public ResponseEntity<Playlist> saveTrack(@RequestBody Playlist tp){
		Playlist p = serv.savePlaylist(tp);
		return ResponseEntity.status(HttpStatus.CREATED).body(p);
	}
	@GetMapping("/tracks")
	public ResponseEntity<List<Playlist>> getAllTracks(){
		return ResponseEntity.ok(serv.getPlayList());
	}
    @GetMapping("/tracks/{id}")
	 public ResponseEntity<Playlist> getById(@PathVariable Integer id) {
	        return ResponseEntity.ok(serv.getByPlaylistId(id));
	    }
    
     @DeleteMapping("/{id}")
     public ResponseEntity<Void> delete(@PathVariable Integer id) {
        serv.deletePlaylist(id);
        return ResponseEntity.noContent().build();
    }
	
}
