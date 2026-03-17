package hcl.springboot.musicstream.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import hcl.springboot.musicstream.model.Playlist;

public interface PlaylistRepo extends JpaRepository<Playlist, Integer>{}
