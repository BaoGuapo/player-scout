package com.example.football_ai.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "players")
@Data
public class Player {

    @Id
    @Column(name = "player_id")
    private Long playerId;

    private String shortName;
    private String playerPositions;
    private Integer overall;
    private Integer potential;
    private Double valueEur;
    private Double wageEur;
    private Integer age;
    private Integer heightCm;
    private Integer weightKg;
    private String clubName;
    private String leagueName;
    private Integer leagueLevel;

    private Integer clusterStyle;

    @Column(columnDefinition = "TEXT")
    private String playerTags;

    @Column(columnDefinition = "TEXT")
    private String playerTraits;

    private String preferredFoot;
    private Integer weakFoot;
    private Integer attWorkRate;
    private Integer defWorkRate;
    private Double releaseClauseEur;

    private Integer attackingCrossing;
    private Integer attackingFinishing;
    private Integer attackingShortPassing;
    private Integer skillDribbling;
    private Integer skillLongPassing;
    private Integer skillBallControl;
    private Integer movementAcceleration;
    private Integer movementSprintSpeed;
    private Integer movementReactions;
    private Integer powerShotPower;
    private Integer powerStamina;
    private Integer mentalityInterceptions;
    private Integer mentalityVision;
    private Integer mentalityComposure;
    private Integer defendingMarkingAwareness;
    private Integer defendingStandingTackle;
    private Integer defendingSlidingTackle;

    private Integer goalkeepingDiving;
    private Integer goalkeepingHandling;
    private Integer goalkeepingKicking;
    private Integer goalkeepingPositioning;
    private Integer goalkeepingReflexes;
}