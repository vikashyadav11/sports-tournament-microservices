package com.vikash.sports_team.client;

import com.vikash.sports_team.dto.TournamentResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "TOURNAMENT-SERVICE")
public interface TournamentClient {

    @GetMapping("/tournaments/{id}")
    TournamentResponse getTournament(
            @PathVariable Long id);

}