package site.kroaddy.api.test.b.review.domain;

import jakarta.persistence.*;
import lombok.*;
import site.kroaddy.api.test.b.user.domain.User;


@Entity
@Table(name = "reviews")
@Data
@Builder
public class Review {

    @Id
    private String reviewId;


    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
