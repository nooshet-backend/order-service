package org.nooshet.video.repository;

import org.nooshet.video.entity.FoodVideoLike;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodVideoLikeRepository extends JpaRepository<FoodVideoLike, Long> {

    boolean existsByVideoIdAndAccountId(Long videoId, Long accountId);
}
