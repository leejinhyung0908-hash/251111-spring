package site.kroaddy.api.soccer.service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import site.kroaddy.api.common.domain.Messenger;
import site.kroaddy.api.soccer.player.service.PlayerService;
import site.kroaddy.api.soccer.schedule.service.ScheduleService;
import site.kroaddy.api.soccer.stadium.service.StadiumService;
import site.kroaddy.api.soccer.team.service.TeamService;

/**
 * 퍼사드 패턴을 사용한 통합 검색 서비스
 * 여러 도메인(player, schedule, stadium, team)의 검색 기능을 단일 인터페이스로 제공
 */
@Service
@RequiredArgsConstructor
public class SoccerSearchFacade {

    private final PlayerService playerService;
    private final ScheduleService scheduleService;
    private final StadiumService stadiumService;
    private final TeamService teamService;

    /**
     * 도메인 타입에 따라 적절한 서비스로 검색 요청을 라우팅
     * 
     * @param domainType 도메인 타입 (player, schedule, stadium, team)
     * @param keyword    검색어
     * @return 검색 결과
     */
    public Messenger findByKeyword(String domainType, String keyword) {
        System.out.println("=== 퍼사드 패턴: 통합 검색 요청 ===");
        System.out.println("도메인 타입: " + domainType);
        System.out.println("검색어: " + keyword);
        System.out.println("================================");

        switch (domainType.toLowerCase()) {
            case "player":
                return playerService.findByKeyword(keyword);
            case "schedule":
                return scheduleService.findByKeyword(keyword);
            case "stadium":
                return stadiumService.findByKeyword(keyword);
            case "team":
                return teamService.findByKeyword(keyword);
            default:
                System.out.println("[에러] 알 수 없는 도메인 타입: " + domainType);
                return Messenger.builder()
                        .code(400)
                        .message("알 수 없는 도메인 타입: " + domainType)
                        .build();
        }
    }
}
