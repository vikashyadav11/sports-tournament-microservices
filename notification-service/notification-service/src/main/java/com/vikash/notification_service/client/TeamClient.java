package com.vikash.notification_service.client;

import com.vikash.notification_service.dto.TeamRegistrationResponse;
import com.vikash.notification_service.dto.TeamResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "TEAM-SERVICE")
public interface TeamClient {

    @GetMapping("/teams/registrations")
    List<TeamRegistrationResponse> getRegistrations();

    @GetMapping("/teams/{teamId}")
    TeamResponse getTeam(
            @PathVariable Long teamId
    );
}