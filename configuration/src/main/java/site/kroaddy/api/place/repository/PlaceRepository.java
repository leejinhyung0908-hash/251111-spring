package site.kroaddy.api.place.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import site.kroaddy.api.common.domain.Messenger;
import site.kroaddy.api.place.domain.PlaceDTO;

@Repository
public class PlaceRepository {

    public Messenger save(PlaceDTO placeDTO) {
        return Messenger.builder()
                .code(200)
                .message("Place saved successfully")
                .build();
    }

    public Messenger saveAll(List<PlaceDTO> places) {

        // 터미널에 관광지 정보 출력
        System.out.println("==========================================");
        System.out.println("           모든 관광지 정보 출력");
        System.out.println("==========================================");

        for (int i = 0; i < places.size(); i++) {
            PlaceDTO place = places.get(i);
            System.out.println("\n--- 관광지 " + (i + 1) + " ---");
            System.out.println("관광지 ID: " + place.getId());
            System.out.println("관광지 이름: " + place.getPlaceName());
            System.out.println("도로명 주소: " + place.getAddressRoad());
            System.out.println("지번 주소: " + place.getAddressJibun());
            System.out.println("위도: " + place.getLatitude());
            System.out.println("경도: " + place.getLongitude());
            System.out.println("관광지 소개: " + place.getDescription());
            System.out.println("관리기관 전화번호: " + place.getPhoneNumber());
        }

        System.out.println("==========================================");
        System.out.println(" 관광지 데이터 로드 완료: " + places.size() + "개 관광지가 성공적으로 로드되었습니다.");

        return Messenger.builder()
                .code(200)
                .message("All places saved successfully")
                .build();
    }

    public Messenger update(PlaceDTO place) {
        return Messenger.builder()
                .code(200)
                .message("Place updated successfully")
                .build();
    }

    public Messenger delete(String id) {
        return Messenger.builder()
                .code(200)
                .message("Place deleted successfully")
                .build();
    }

    public Messenger findById(String id) {
        return Messenger.builder()
                .code(200)
                .message("Place found successfully")
                .build();
    }

    public Messenger findAll() {
        return Messenger.builder()
                .code(200)
                .message("All places found successfully")
                .build();
    }

}
