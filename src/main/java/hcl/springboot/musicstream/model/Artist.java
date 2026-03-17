package hcl.springboot.musicstream.model;

import java.util.List;

import org.apache.commons.lang3.builder.ToStringExclude;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Artist {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer aId;
	private String artistName;
	private String bio;
	private String genre;
	private String origin;
	private String formedYear;
	private String socialLink;
	private String image;
	@OneToMany(mappedBy = "artist" , cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonManagedReference
	private List<TracksProduced> trackList;
}
