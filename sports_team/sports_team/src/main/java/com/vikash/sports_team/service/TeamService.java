package com.vikash.sports_team.service;

import com.vikash.sports_team.client.TournamentClient;
import com.vikash.sports_team.dto.TeamRequest;
import com.vikash.sports_team.dto.TournamentResponse;
import com.vikash.sports_team.entity.Team;
import com.vikash.sports_team.entity.TeamMember;
import com.vikash.sports_team.entity.TeamRegistration;
import com.vikash.sports_team.exception.BadRequestException;
import com.vikash.sports_team.exception.ResourceNotFoundException;
import com.vikash.sports_team.exception.ServiceUnavailableException;
import com.vikash.sports_team.repository.TeamMemberRepository;
import com.vikash.sports_team.repository.TeamRegistrationRepository;
import com.vikash.sports_team.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


import java.util.List;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
@RequiredArgsConstructor
@Slf4j
public class TeamService {

    private final TeamRepository teamRepository;
    private final TeamMemberRepository teamMemberRepository;
    private final TournamentClient tournamentClient;
    private final TeamRegistrationRepository teamRegistrationRepository;


    @CircuitBreaker(
            name = "tournamentService",
            fallbackMethod = "createTeamFallback"
    )
    public Team createTeam(
            TeamRequest request,
            String captainEmail) {

        log.info("Creating team: {}", request.getTeamName());

        TournamentResponse tournament =
                tournamentClient.getTournament(request.getTournamentId());

        log.info("Tournament {} verified successfully",
                request.getTournamentId());

        Team team = Team.builder()
                .teamName(request.getTeamName())
                .captainEmail(captainEmail)
                .tournamentId(request.getTournamentId())
                .build();

        log.info("Team {} created successfully",
                team.getTeamName());

        return teamRepository.save(team);
    }


    public Team createTeamFallback(
            TeamRequest request,
            String captainEmail,
            Exception ex) {

        log.error("Circuit Breaker Activated: {}", ex.getMessage());

        throw new ServiceUnavailableException(
                "Tournament Service is temporarily unavailable. Please try again later."
        );
    }


    public TeamMember joinTeam(Long teamId,
                               String playerEmail) {

        log.info("Player {} attempting to join Team {}", playerEmail, teamId);
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() ->
                   new ResourceNotFoundException("Team not found"));

        if(teamMemberRepository
                .existsByTeamIdAndPlayerEmail(
                        teamId,
                        playerEmail)) {
            log.warn("Player {} already joined Team {}", playerEmail, teamId);
            throw new BadRequestException("Player already joined this team");
        }

        TeamMember member = TeamMember.builder()
                .teamId(teamId)
                .playerEmail(playerEmail)
                .build();

        log.info("Player {} joined Team {}", playerEmail, teamId);
        return teamMemberRepository.save(member);
    }

    public List<TeamMember> getTeamMembers(Long teamId) {
        return teamMemberRepository.findByTeamId(teamId);
    }

    public TeamRegistration registerTeam(
            Long teamId,
            Long tournamentId) {

        log.info("Registering Team {} for Tournament {}", teamId, tournamentId);
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Team not found"));

        try {

            tournamentClient.getTournament(tournamentId);

        } catch (Exception e) {

            throw new ResourceNotFoundException(
                    "Tournament not found");
        }

        if (teamRegistrationRepository
                .existsByTeamIdAndTournamentId(
                        teamId,
                        tournamentId)) {
            log.warn("Team {} already registered for Tournament {}", teamId, tournamentId);
            throw new BadRequestException(
                    "Team already registered");
        }

        TeamRegistration registration =
                TeamRegistration.builder()
                        .teamId(teamId)
                        .tournamentId(tournamentId)
                        .build();

        log.info("Team {} registered for Tournament {} successfully", teamId, tournamentId);
        return teamRegistrationRepository
                .save(registration);
    }

    public Team getTeam(Long teamId) {

        return teamRepository.findById(teamId)
                .orElseThrow(() ->
                        {
                            log.warn("Team not found: {}", teamId);
                            return new ResourceNotFoundException("Team not found");
                        });
    }

    public List<TeamRegistration> getAllRegistrations() {

        return teamRegistrationRepository.findAll();
    }



}