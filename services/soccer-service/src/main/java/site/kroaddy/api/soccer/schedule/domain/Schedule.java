package site.kroaddy.api.soccer.schedule.domain;

import jakarta.persistence.*;
import lombok.*;
import site.kroaddy.api.soccer.stadium.domain.Stadium;

@Entity
@Table(name = "schedules")
@Data
@Builder
public class Schedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String stadiumUk;

    private String scheDate;

    private String gubun;

    private Integer homeScore;
    private Integer awayScore;

    private String homeTeamUk;
    private String awayTeamUk;

    @ManyToOne
    @JoinColumn(name = "stadium_id")
    private Stadium stadium;
}
