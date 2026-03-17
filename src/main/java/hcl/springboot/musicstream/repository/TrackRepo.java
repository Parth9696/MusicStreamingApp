package hcl.springboot.musicstream.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import hcl.springboot.musicstream.model.TracksProduced;

public interface TrackRepo extends JpaRepository<TracksProduced	, Integer> {}
