package com.revplay.revplay_playback_service.service;

import com.revplay.revplay_playback_service.client.CatalogClient;
import com.revplay.revplay_playback_service.dto.request.AddToQueueRequest;
import com.revplay.revplay_playback_service.model.QueueSong;
import com.revplay.revplay_playback_service.repository.QueueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlaybackService {

    private final QueueRepository queueRepository;
    private final CatalogClient catalogClient;

    public QueueSong addToQueue(Long userId, AddToQueueRequest request) {

        int position = queueRepository.countByUserId(userId) + 1;

        QueueSong queueSong = QueueSong.builder()
                .userId(userId)
                .songId(request.getSongId())
                .position(position)
                .build();

        return queueRepository.save(queueSong);
    }

    public List<Object> getQueue(Long userId) {

        List<QueueSong> queue = queueRepository
                .findByUserIdOrderByPositionAsc(userId);

        List<Long> songIds = queue.stream()
                .map(QueueSong::getSongId)
                .toList();

        return catalogClient.getSongsByIds(songIds);
    }
}