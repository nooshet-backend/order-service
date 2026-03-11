package org.nooshet.video.service;

import org.nooshet.video.dto.FoodVideoResponse;

import java.util.List;

public interface FoodVideoService {

    List<FoodVideoResponse> getVideos();

    void view(Long videoId);

    void like(Long videoId, Long accountId);

    void share(Long videoId, Long accountId, String platform);

}
