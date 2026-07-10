package com.vikash.sports_team.repository;

import com.vikash.sports_team.entity.TeamRegistration;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeamRegistrationRepository
        extends JpaRepository<TeamRegistration, Long> {

    boolean existsByTeamIdAndTournamentId(
            Long teamId,
            Long tournamentId
    );
}