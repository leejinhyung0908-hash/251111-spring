package site.kroaddy.api.test.b.preference.domain;

import jakarta.persistence.*;
import lombok.*;
import site.kroaddy.api.test.b.user.domain.User;

@Entity
@Table(name = "preferences")
@Data
@Builder
public class Preference {

    @Id
    private String preferenceId;


    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
