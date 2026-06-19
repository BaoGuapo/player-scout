package com.example.football_ai.repository;

import org.springframework.data.repository.query.Param;
import com.example.football_ai.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {

    @Query("SELECT DISTINCT p.clubName FROM Player p WHERE p.clubName IS NOT NULL ORDER BY p.clubName")
    List<String> findDistinctClubs();

    @Query("SELECT DISTINCT p.leagueName FROM Player p WHERE p.leagueName IS NOT NULL ORDER BY p.leagueName")
    List<String> findDistinctLeagues();
    @Query(value = "SELECT * FROM players WHERE " +
            "(:name = '' OR short_name LIKE CONCAT('%', :name, '%')) AND " +
            "(:pos = '' OR player_positions LIKE CONCAT('%', :pos, '%')) AND " +
            "(:club = '' OR club_name = :club) AND " +
            "(:league = '' OR league_name = :league) AND " +
            "(:minAge IS NULL OR age >= :minAge) AND " +
            "(:maxAge IS NULL OR age <= :maxAge) " +
            "ORDER BY overall DESC LIMIT 50", nativeQuery = true)
    List<Player> searchGeneral(
            @Param("name") String name,
            @Param("pos") String pos,
            @Param("club") String club,
            @Param("league") String league,
            @Param("minAge") Integer minAge,
            @Param("maxAge") Integer maxAge
    );
    @Query("SELECT p FROM Player p WHERE " +
            "(:attWorkRate IS NULL OR p.attWorkRate = :attWorkRate) AND " +
            "(:defWorkRate IS NULL OR p.defWorkRate = :defWorkRate) AND " +
            "(:minAge IS NULL OR p.age >= :minAge) AND " +
            "(:maxAge IS NULL OR p.age <= :maxAge)")
    List<Player> findPlayersByFilters(
            @Param("attWorkRate") String attWorkRate,
            @Param("defWorkRate") String defWorkRate,
            @Param("minAge") Integer minAge,
            @Param("maxAge") Integer maxAge
    );
    @Query(value = "SELECT * FROM players WHERE " +
            "player_positions LIKE CONCAT('%', :pos, '%') " +
            "AND cluster_style = :clusterId " +
            "AND (:maxWage IS NULL OR wage_eur <= :maxWage) " +
            "AND (:maxAge IS NULL OR age <= :maxAge) " +
            "ORDER BY overall DESC LIMIT 15", nativeQuery = true)
    List<Player> scoutByKMeansCluster(
            @Param("pos") String pos,
            @Param("clusterId") Integer clusterId,
            @Param("maxWage") Integer maxWage,
            @Param("maxAge") Integer maxAge
    );


    @Query(value = "SELECT * FROM players WHERE " +
            "player_positions LIKE CONCAT('%', :pos, '%') " +
            "AND (:clusterId = 0 OR cluster_style = :clusterId) " +
            "AND (:minAge IS NULL OR age >= :minAge) " +
            "AND (:maxAge IS NULL OR age <= :maxAge) " +
            "AND (:minHeight IS NULL OR height_cm >= :minHeight) " +
            "AND (:foot = '' OR preferred_foot = :foot) " +
            "AND (:attWorkRate IS NULL OR att_work_rate = :attWorkRate) " +
            "AND (:defWorkRate IS NULL OR def_work_rate = :defWorkRate) " +
            "ORDER BY potential DESC, overall DESC LIMIT 15", nativeQuery = true)
    List<Player> scoutByAdvancedKMeans(
            @Param("pos") String pos,
            @Param("clusterId") Integer clusterId,
            @Param("minAge") Integer minAge,
            @Param("maxAge") Integer maxAge,
            @Param("minHeight") Integer minHeight,
            @Param("foot") String foot,
            @Param("attWorkRate") Integer attWorkRate,
            @Param("defWorkRate") Integer defWorkRate
    );

    Player findByShortName(String name);
}