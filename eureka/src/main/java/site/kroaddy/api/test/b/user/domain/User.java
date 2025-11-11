package site.kroaddy.api.test.b.user.domain;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import site.kroaddy.api.test.b.history.domain.History;
import site.kroaddy.api.test.b.preference.domain.Preference;
import site.kroaddy.api.test.b.review.domain.Review;
import site.kroaddy.api.test.b.urgent.domain.Urgent;

@Entity
@Table(name = "users")
@Data
@Builder
public class User {

    @Id
    private String userId;

    

    // 🔹 관계 설정
    @OneToMany(mappedBy = "user")
    private List<Preference> preferences;

    @OneToMany(mappedBy = "user")
    private List<Review> reviews;

    @OneToMany(mappedBy = "user")
    private List<History> historys;
    
    @OneToMany(mappedBy = "user")
    private List<Urgent> urgents;
}