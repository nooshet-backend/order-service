package org.nooshet.video.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(
        name = "food_video_share",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"video_id", "account_id", "platform"}
                )
        }
)
@Getter
@Setter
public class FoodVideoShare extends BaseAuditableEntity {

    @Column(name = "video_id", nullable = false)
    private Long videoId;

    @Column(name = "account_id", nullable = false)
    private Long accountId;

    @Column(name = "platform", nullable = false)
    private String platform;

    public FoodVideoShare() {

    }

    public FoodVideoShare(Long videoId, Long accountId, String platform) {
        this.videoId = videoId;
        this.accountId = accountId;
        this.platform = platform;
    }
}
