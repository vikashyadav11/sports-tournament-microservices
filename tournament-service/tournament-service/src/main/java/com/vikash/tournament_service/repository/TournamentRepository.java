package com.vikash.tournament_service.repository;

import com.vikash.tournament_service.entity.Tournament;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TournamentRepository
        extends JpaRepository<Tournament, Long> {
}