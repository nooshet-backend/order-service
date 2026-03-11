package org.nooshet.video.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(
        name = "food_video_like",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"video_id", "account_id"})
        }
)
@Getter
@Setter
public class FoodVideoLike extends BaseAuditableEntity {

    @Column(name = "video_id", nullable = false)
    private Long videoId;

    @Column(name = "account_id", nullable = false)
    private Long accountId;
}