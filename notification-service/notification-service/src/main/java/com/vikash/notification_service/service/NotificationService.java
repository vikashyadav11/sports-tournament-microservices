package com.vikash.notification_service.service;

import com.vikash.notification_service.client.TeamClient;
import com.vikash.notification_service.client.TournamentClient;
import com.vikash.notification_service.dto.TeamRegistrationResponse;
import com.vikash.notification_service.dto.TeamResponse;
import com.vikash.notification_service.dto.TournamentResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class NotificationService {

    private final TeamClient teamClient;
    private final TournamentClient tournamentClient;
    private final AiReminderService aiReminderService;

    public void generateReminder() {

        log.info("Fetching team registrations...");
        List<TeamRegistrationResponse> registrations =
                teamClient.getRegistrations();

        if (registrations == null ||
                registrations.isEmpty()) {

            log.info("No team registrations found.");
            return;
        }
        log.info("Found {} registrations.", registrations.size());

        for (TeamRegistrationResponse registration
                : registrations) {

            TeamResponse team =
                    teamClient.getTeam(registration.getTeamId());
            log.info("Processing Team: {}", team.getTeamName());

            TournamentResponse tournament =
                    tournamentClient.getTournament(registration.getTournamentId());
            log.info("Processing Tournament: {}", tournament.getName());

            log.info("Generating AI reminder...");
            String reminder =
                    aiReminderService.generateReminder(
                            team.getCaptainEmail(),
                            team.getTeamName(),
                            tournament.getName()
                    );
            log.info(
                    "Reminder generated for Team {}",
                    team.getTeamName()
            );

            System.out.println(
                    "\n=================================\n"
                            + "TEAM ID : "
                            + registration.getTeamId()
                            + "\n"
                            + reminder
                            + "\n=================================\n"
            );
        }
    }
}