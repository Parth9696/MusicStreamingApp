package hcl.springboot.musicstream.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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

import hcl.springboot.musicstream.exception.ArtistException;
import hcl.springboot.musicstream.model.Artist;
import hcl.springboot.musicstream.services.Services;

@RestController
@RequestMapping("/music/platform/v1")
public class ArtistController {

	private Services serv;
	
    @Autowired
	public ArtistController(Services serv) {
		super();
		this.serv = serv;
	}
    @PostMapping("/artists")
	public ResponseEntity<Artist> save(@RequestBody Artist art){
		return new ResponseEntity<Artist>(serv.save(art),HttpStatus.OK);
	}
    @GetMapping("/artists")
	public ResponseEntity<List<Artist>> getAll(){
		return new ResponseEntity<List<Artist>>(serv.getAllArtist(),HttpStatus.OK);
	}
    @GetMapping("artists/{id}")
	public ResponseEntity<Artist> findbyId(@PathVariable Integer id) throws ArtistException{
		return new ResponseEntity<Artist>(serv.findById(id),HttpStatus.OK);
	}
    @PutMapping("/artists/{id}")
    public ResponseEntity<String> updateArtist(@PathVariable Integer id, Artist art) throws ArtistException{
    	return new ResponseEntity<String>(serv.updateArtist(id, art),HttpStatus.OK);
    }
    @DeleteMapping("/artist/{id}")
    public ResponseEntity<String> deleteArtist(@PathVariable  Integer id) throws ArtistException{
    	serv.deleteArtist(id);
    	return ResponseEntity.noContent().build();
    }
}
