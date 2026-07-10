package com.vikash.tournament_service.service;

import com.vikash.tournament_service.dto.CreateTournamentRequest;
import com.vikash.tournament_service.entity.Tournament;
import com.vikash.tournament_service.entity.TournamentStatus;
import com.vikash.tournament_service.exception.ResourceNotFoundException;
import com.vikash.tournament_service.repository.TournamentRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class TournamentService {

    private final TournamentRepository repository;

    public TournamentService(
            TournamentRepository repository) {
        this.repository = repository;
    }


    public Tournament createTournament(
            CreateTournamentRequest request,
            String createdBy){

        log.info("Creating tournament {}",request.getName());
        Tournament tournament =
                Tournament.builder()
                        .name(request.getName())
                        .sport(request.getSport())
                        .location(request.getLocation())
                        .startDate(request.getStartDate())
                        .endDate(request.getEndDate())
                        .status(TournamentStatus.UPCOMING)
                        .createdBy(createdBy)
                        .build();
        log.info(
                "Tournament created successfully: {}",
                tournament.getName());
        return repository.save(tournament);

    }

    public List<Tournament> getAllTournaments() {
        return repository.findAll();
    }

    public Tournament getTournamentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> {

                    log.warn(
                            "Tournament not found: {}",
                            id);

                    return new ResourceNotFoundException(
                            "Tournament Not Found");
                });
    }
}