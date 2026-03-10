package com.revplay.revplay_playback_service.controller;

import com.revplay.revplay_playback_service.dto.request.AddToQueueRequest;
import com.revplay.revplay_playback_service.model.QueueSong;

import com.revplay.revplay_playback_service.service.PlaybackService;
import com.revplay.revplay_security.model.JwtUser;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/revplay/playback")
@RequiredArgsConstructor
public class PlaybackController {

    private final PlaybackService playbackService;

    @PostMapping("/queue")
    public ResponseEntity<QueueSong> addToQueue(
            @RequestBody AddToQueueRequest request,
            Authentication authentication) {

        JwtUser jwtUser = (JwtUser) authentication.getPrincipal();

        Long userId = jwtUser.getUserId();

        return ResponseEntity.ok(
                playbackService.addToQueue(userId, request)
        );
    }

    @GetMapping("/queue")
    public ResponseEntity<List<Object>> getQueue(
            Authentication authentication) {

        JwtUser jwtUser = (JwtUser) authentication.getPrincipal();

        Long userId = jwtUser.getUserId();

        return ResponseEntity.ok(
                playbackService.getQueue(userId)
        );
    }
}