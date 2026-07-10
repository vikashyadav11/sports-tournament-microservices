package com.vikash.tournament_service.controller;

import com.vikash.tournament_service.dto.CreateTournamentRequest;
import com.vikash.tournament_service.entity.Tournament;
import com.vikash.tournament_service.service.TournamentService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/tournaments")
public class TournamentController {

    private final TournamentService service;

    public TournamentController(
            TournamentService service) {
        this.service = service;
    }

    @PreAuthorize(
            "hasRole('ADMIN') or hasRole('ORGANIZER')"
    )
    @PostMapping
    public Tournament createTournament(
            @Valid
            @RequestBody CreateTournamentRequest request,
            Authentication authentication) {

        log.info("Create tournament request received");
        return service.createTournament(
                request,
                authentication.getName()
        );
    }

    @GetMapping
    public List<Tournament> getAllTournaments() {
        return service.getAllTournaments();
    }

    @GetMapping("/{id}")
    public Tournament getTournamentById(
            @PathVariable Long id) {

        return service.getTournamentById(id);
    }

}