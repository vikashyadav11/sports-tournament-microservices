package com.vikash.sports_team.repository;

import com.vikash.sports_team.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeamRepository extends JpaRepository<Team, Long> {
}