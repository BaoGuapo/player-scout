package com.example.football_ai.service;

import com.example.football_ai.model.Player;
import com.example.football_ai.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerService {

    @Autowired
    private PlayerRepository playerRepository;

    public Iterable<Player> getTop50Players() {
        return playerRepository.findAll(PageRequest.of(0, 50));
    }

    public List<Player> findPlayersByRoleTask(String pos, String role,
                                              Integer minAge, Integer maxAge,
                                              Integer minHeight, String foot,
                                              Integer attWorkRate, Integer defWorkRate) {

        Integer targetCluster = 0;

        if (role != null) {
            switch (role) {
                case "Destroyer":
                case "Defensive fullback":
                    targetCluster = 8;
                    break;
                case "Build up":
                case "Anchor man":
                    targetCluster = 7;
                    break;
                case "Box-to-box":
                case "Orchestrator":
                case "Cross specialist":
                    targetCluster = 4;
                    break;
                case "Prolific winger":
                case "Roaming flank":
                    targetCluster = 5;
                    break;
                case "Deep-lying forward":
                case "Target man":
                    targetCluster = 6;
                    break;
                case "Hole player":
                case "Goal poacher":
                    targetCluster = 1;
                    break;
                case "Attacking Goalkeeper":
                case "Defensive Goalkeeper":
                    targetCluster = 2;
                    break;
            }
        }

        String safeFoot = (foot == null || foot.equals("Bất kỳ")) ? "" : foot;

        return playerRepository.scoutByAdvancedKMeans(pos, targetCluster, minAge, maxAge, minHeight, safeFoot, attWorkRate, defWorkRate);
    }
}