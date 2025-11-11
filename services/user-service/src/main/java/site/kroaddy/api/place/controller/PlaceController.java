package site.kroaddy.api.place.controller;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import site.kroaddy.api.common.domain.Messenger;
import site.kroaddy.api.place.domain.PlaceDTO;
import site.kroaddy.api.place.service.PlaceSerivce;

@RestController
@RequiredArgsConstructor
@RequestMapping("/places")
public class PlaceController {

    private final PlaceSerivce placeService;

    @PostMapping("")
    public String save(PlaceDTO place) {
        Messenger messenger = placeService.save(place);
        messenger = Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
        return "places/list";
    }

    @PostMapping("/all")
    public String saveAll() {
        try {
            // CSV 파일 경로
            String csvFilePath = "src/main/resources/static/csv/전국관광지정보표준데이터.csv";

            // CSV 파일 읽기
            FileReader reader = new FileReader(csvFilePath);
            CSVParser parser = new CSVParser(reader,
                    CSVFormat.DEFAULT.withFirstRecordAsHeader());

            List<PlaceDTO> places = new ArrayList<>();

            int count = 0;

            // 처음 5개의 데이터만 읽기
            for (CSVRecord record : parser) {
                if (count >= 5)
                    break;

                PlaceDTO place = PlaceDTO.builder()
                        .id(Long.parseLong(record.get("관광지명"))) // 관광지명을 id로 매핑
                        .placeName(record.get("관광지명"))
                        .addressRoad(record.get("소재지도로명주소"))
                        .addressJibun(record.get("소재지지번주소"))
                        .latitude(record.get("위도"))
                        .longitude(record.get("경도"))
                        .description(record.get("관광지소개"))
                        .phoneNumber(record.get("관리기관전화번호"))
                        .build();

                places.add(place);
                count++;
            }

            parser.close();
            reader.close();

            Messenger result = placeService.saveAll(places);

            // Messenger 객체로 성공 메시지만 설정

            Messenger messenger = Messenger.builder()
                    .code(200)
                    .message(result.getMessage())
                    .build();
            return "places/list";

        } catch (IOException e) {
            Messenger messenger = Messenger.builder()
                    .code(500)
                    .message("CSV 파일을 읽는 중 오류가 발생했습니다: " + e.getMessage())
                    .build();
            return "places/list";
        }

    }

    @PutMapping("/{id}")
    public String update(PlaceDTO place) {
        Messenger messenger = placeService.update(place);
        messenger = Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
        return "places/detail";
    }

    @DeleteMapping("/{id}")
    public String delete(String id) {
        Messenger messenger = placeService.delete(id);
        messenger = Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
        return "places/detail";
    }

    @GetMapping("/id/{id}")
    public String findById(String id) {
        Messenger messenger = placeService.findById(id);
        messenger = Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
        return "places/detail";
    }

    @GetMapping("/all")
    public String findAll() {
        Messenger messenger = placeService.findAll();
        messenger = Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
        return "places/detail";
    }
}
