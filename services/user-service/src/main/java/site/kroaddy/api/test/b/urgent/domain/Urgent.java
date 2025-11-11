package site.kroaddy.api.test.b.urgent.domain;

import jakarta.persistence.*;
import lombok.*;
import site.kroaddy.api.test.b.user.domain.User;


@Entity
@Table(name = "urgents")
@Data
@Builder
public class Urgent {

    @Id
    private String urgentId;


    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
