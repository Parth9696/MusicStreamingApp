package hcl.springboot.musicstream.services;

import java.util.List;


import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import hcl.springboot.musicstream.exception.ArtistException;
import hcl.springboot.musicstream.exception.TrackException;
import hcl.springboot.musicstream.model.Artist;
import hcl.springboot.musicstream.model.Playlist;
import hcl.springboot.musicstream.model.TracksProduced;
import hcl.springboot.musicstream.repository.ArtistRepo;
import hcl.springboot.musicstream.repository.PlaylistRepo;
import hcl.springboot.musicstream.repository.TrackRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Validated
public class Services {

	
	private final ArtistRepo artistRepo;
    private final TrackRepo  trackRepo;
	private final PlaylistRepo playlistRepo;
	
	public Artist save(Artist art) {
	  return artistRepo.save(art);
		
	}
	public List<Artist> getAllArtist() {
		return artistRepo.findAll();
	}
	public Artist findById(Integer id) throws ArtistException{
		return artistRepo.findById(id).orElseThrow(()->new ArtistException("Artist Not Found"));
	}
	public String updateArtist(Integer id, Artist art) throws ArtistException {
		Artist a = artistRepo.findById(id).orElseThrow(()->new ArtistException("Artist Not Found"));
		
		a.setGenre(art.getGenre());
		a.setOrigin(art.getOrigin());
		artistRepo.save(a);
		return "Artist Updated";
	}
	public String deleteArtist(Integer id) throws ArtistException {
		Artist a = artistRepo.findById(id).orElseThrow(()->new ArtistException("Artist Not Found"));
		artistRepo.delete(a);
		return "Artist Deleted";
	}
	
	//Track Services

    public TracksProduced saveTrack(Integer id, TracksProduced track) throws TrackException {
    	Artist art = artistRepo.findById(id).orElseThrow(()->new TrackException("Artist Not Found"));
    	track.setArtist(art);
        return trackRepo.save(track);
    }

    public List<TracksProduced> getAllTracks() {
        return trackRepo.findAll();
    }

    public TracksProduced getById(Integer id) throws TrackException{
        return trackRepo.findById(id).orElseThrow(() -> new TrackException("Track not found with id: " + id));
    }

    public void deleteTrack(Integer id) throws TrackException{
           TracksProduced track = trackRepo.findById(id)
                   .orElseThrow(() -> new TrackException("Track not found with id: " + id));
           trackRepo.delete(track);
       }

    public TracksProduced update(Integer id, TracksProduced newTrack) throws TrackException {
        TracksProduced oldTrack = trackRepo.findById(id)
                .orElseThrow(() -> new TrackException("Track not found with id: " + id));

        oldTrack.setTilte(newTrack.getTilte());
        oldTrack.setAlbumName(newTrack.getAlbumName());
        oldTrack.setReleaseDate(newTrack.getReleaseDate());
        oldTrack.setDuration(newTrack.getDuration());
        oldTrack.setGenre(newTrack.getGenre());
        oldTrack.setDescription(newTrack.getDescription());
        oldTrack.setPlayCount(newTrack.getPlayCount());

        oldTrack.setCoverImage(newTrack.getCoverImage());

               return trackRepo.save(oldTrack);
           }

    //Playlist services


    public Playlist savePlaylist(Playlist play) {
        return playlistRepo.save(play);
    }

    public List<Playlist> getPlayList() {
        return playlistRepo.findAll();
    }

    public Playlist getByPlaylistId(Integer id) {
    	
        return playlistRepo.findById(id).orElseThrow(() -> new RuntimeException("Playlist not found with id: " + id));
    }
    public void deletePlaylist(Integer id) {
        Playlist play = playlistRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Playlsit not found with id: " + id));
        playlistRepo.delete(play);
    }
}
