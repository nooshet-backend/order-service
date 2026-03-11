package org.nooshet.video.repository;

import org.nooshet.video.entity.FoodVideoShare;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodVideoShareRepository extends JpaRepository<FoodVideoShare, Long> {

    boolean existsByVideoIdAndAccountIdAndPlatform(Long videoId, Long accountId, String platform);
}
