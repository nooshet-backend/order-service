package org.nooshet.video.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "food_video")
@EqualsAndHashCode(callSuper = true)
public class FoodVideo extends BaseAuditableEntity {

    @Column(name = "chef_account_id", nullable = false)
    private Long chefAccountId;

    @Column(name = "video_url", nullable = false)
    private String videoUrl;

    @Column(name = "cover_url", nullable = false)
    private String coverUrl;

    @Column(name = "menu_item_id", nullable = false)
    private Long menuItemId;

    @Column(name = "active")
    private boolean active = true;
}
