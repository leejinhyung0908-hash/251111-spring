package site.kroaddy.api.test.b.history.domain;

import jakarta.persistence.*;
import lombok.*;
import site.kroaddy.api.test.b.user.domain.User;

@Entity
@Table(name = "historys")
@Data
@Builder
public class History {

    @Id
    private String historyId;


    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
