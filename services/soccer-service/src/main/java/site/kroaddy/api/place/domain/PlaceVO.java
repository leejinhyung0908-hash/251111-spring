package site.kroaddy.api.place.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlaceVO {
    private Long id;
    private String placeName;
    private String addressRoad;
    private String addressJibun;
    private String latitude;
    private String longitude;
    private String description;
    private String phoneNumber;
}
