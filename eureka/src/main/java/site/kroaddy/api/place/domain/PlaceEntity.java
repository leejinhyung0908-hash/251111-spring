package site.kroaddy.api.place.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "places")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlaceEntity {
    @Id
    private Long id;
    private String placeName;
    private String addressRoad;
    private String addressJibun;
    private String latitude;
    private String longitude;
    private String description;
    private String phoneNumber;
}
