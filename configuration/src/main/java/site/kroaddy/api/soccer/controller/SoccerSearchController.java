package site.kroaddy.api.soccer.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import site.kroaddy.api.common.domain.Messenger;

/**
 * 통합 검색 컨트롤러
 * React에서 입력한 값을 터미널에 출력하는 엔드포인트
 */
@RestController
@RequestMapping("/soccer/search")
@CrossOrigin(origins = "*") // React와 연결을 위한 CORS 설정
public class SoccerSearchController {

    /**
     * React에서 입력한 검색어를 터미널에 출력 (GET 방식)
     * 
     * @param search 검색어 (선택적)
     * @return 검색 결과
     * 
     *         사용 예시:
     *         GET /soccer/search?search=손흥민
     */
    @GetMapping("")
    public Messenger findByKeyword(@RequestParam Map<String, String> allParams) {
        // 모든 파라미터에서 검색어 찾기
        String searchKeyword = null;

        // 여러 가능한 키 이름 확인
        if (allParams != null && !allParams.isEmpty()) {
            // "search" 키 확인
            if (allParams.containsKey("search")) {
                searchKeyword = allParams.get("search");
            }
            // "keyword" 키 확인
            else if (allParams.containsKey("keyword")) {
                searchKeyword = allParams.get("keyword");
            }
            // "q" 키 확인
            else if (allParams.containsKey("q")) {
                searchKeyword = allParams.get("q");
            }
            // 첫 번째 값 사용
            else {
                searchKeyword = allParams.values().iterator().next();
            }
        }

        // 터미널에 출력
        if (searchKeyword != null && !searchKeyword.trim().isEmpty()) {
            System.out.println("검색어: " + searchKeyword.trim());
        } else {
            System.out.println("검색어: (없음)");
        }
        System.out.flush();

        return Messenger.builder()
                .code(200)
                .message("검색어가 터미널에 출력되었습니다.")
                .build();
    }

    /**
     * React에서 입력한 검색어를 터미널에 출력 (POST 방식)
     * 
     * @param request 검색 요청 객체
     * @return 검색 결과
     * 
     *         사용 예시:
     *         POST /soccer/search
     *         Body: { "search": "손흥민" }
     */
    @PostMapping("")
    public Messenger findByKeywordPost(@RequestBody Map<String, Object> requestBody) {
        // React에서 입력한 값 추출
        String searchKeyword = null;

        if (requestBody != null) {
            // "search" 키로 찾기
            if (requestBody.containsKey("search")) {
                Object searchObj = requestBody.get("search");
                if (searchObj != null) {
                    searchKeyword = searchObj.toString().trim();
                }
            }
            // "search" 키가 없으면 첫 번째 값 사용
            else if (!requestBody.isEmpty()) {
                Object firstValue = requestBody.values().iterator().next();
                if (firstValue != null) {
                    searchKeyword = firstValue.toString().trim();
                }
            }
        }

        // 터미널에 출력
        System.out.println("검색어: " + (searchKeyword != null && !searchKeyword.isEmpty() ? searchKeyword : "(없음)"));
        System.out.flush();

        return Messenger.builder()
                .code(200)
                .message("검색어가 터미널에 출력되었습니다.")
                .build();
    }

    /**
     * 검색 요청 DTO
     */
    public static class SearchRequest {
        private String search;

        public String getSearch() {
            return search;
        }

        public void setSearch(String search) {
            this.search = search;
        }
    }
}
