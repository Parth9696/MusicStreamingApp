package hcl.springboot.musicstream.model;



import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class TracksProduced {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String tilte;
	private String albumName;
	private String releaseDate;
	private String duration;
	private String genre;
	private String description;
	private int playCount;
	private String fileUrl;
	private String coverImage;
	@ManyToOne
	@JoinColumn(name = "artist_id")
	@JsonBackReference
	private Artist artist;
}
