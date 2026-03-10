package com.revplay.revplay_playback_service.repository;

import com.revplay.revplay_playback_service.model.QueueSong;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QueueRepository extends JpaRepository<QueueSong, Long> {

    List<QueueSong> findByUserIdOrderByPositionAsc(Long userId);

    int countByUserId(Long userId);


}