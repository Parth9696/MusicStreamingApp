package hcl.springboot.musicstream.controller;

import java.security.Provider.Service;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hcl.springboot.musicstream.exception.TrackException;
import hcl.springboot.musicstream.model.Artist;
import hcl.springboot.musicstream.model.TracksProduced;
import hcl.springboot.musicstream.services.Services;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/music/platform/v1")
public class TrackController {

	private final Services serv;
	@PostMapping("/tracks/{id}")
	public ResponseEntity<TracksProduced> saveTrack(@PathVariable Integer id , @RequestBody TracksProduced tp) throws TrackException{
		TracksProduced track = serv.saveTrack(id,tp);
		return ResponseEntity.status(HttpStatus.CREATED).body(track);
	}
	@GetMapping("/tracks")
	public ResponseEntity<List<Artist>> getAllTracks(){
		return ResponseEntity.ok(serv.getAllArtist());
	}
    @GetMapping("/tracks/{id}")
	 public ResponseEntity<TracksProduced> getById(@PathVariable Integer id) throws TrackException {
	        return ResponseEntity.ok(serv.getById(id));
	    }
    @PutMapping("/tracks/{id}")
	 public ResponseEntity<TracksProduced> update(@PathVariable Integer id,@RequestBody TracksProduced track) throws TrackException {
	        return ResponseEntity.ok(serv.update(id, track));
	    }
     
     @DeleteMapping("/{id}")
     public ResponseEntity<Void> delete(@PathVariable Integer id) throws TrackException {
        serv.deleteTrack(id);
        return ResponseEntity.noContent().build();
    }
    


}
