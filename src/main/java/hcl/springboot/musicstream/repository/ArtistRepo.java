package hcl.springboot.musicstream.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import hcl.springboot.musicstream.model.Artist;

public interface ArtistRepo extends JpaRepository<Artist, Integer>{}
