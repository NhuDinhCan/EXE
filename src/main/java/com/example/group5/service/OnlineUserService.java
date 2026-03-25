//package com.example.group5.service;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.data.redis.core.StringRedisTemplate;
//import org.springframework.stereotype.Service;
//
//import java.util.HashSet;
//import java.util.Set;
//import java.util.concurrent.TimeUnit;
//import java.util.stream.Collectors;
//
//@Service
//@RequiredArgsConstructor
//public class OnlineUserService {
//
//    private final StringRedisTemplate redis;
//
//    private static final String ONLINE_KEY = "online:users";
//
//    public void userOnline(String email, String sessionId) {
//        // lưu session
//        redis.opsForSet().add(ONLINE_KEY + ":" + email, sessionId);
//
//        // set TTL (heartbeat 60s)
//        redis.expire(ONLINE_KEY + ":" + email, 60, TimeUnit.SECONDS);
//    }
//
//    public void userOffline(String email, String sessionId) {
//        redis.opsForSet().remove(ONLINE_KEY + ":" + email, sessionId);
//    }
//
//    public boolean isOnline(String email) {
//        Long size = redis.opsForSet().size(ONLINE_KEY + ":" + email);
//        return size != null && size > 0;
//    }
//
//    public Set<String> getAllOnlineUsers() {
//        Set<String> keys = redis.keys(ONLINE_KEY + ":*");
//
//        if (keys == null || keys.isEmpty()) {
//            return new HashSet<>();
//        }
//
//        return keys.stream()
//                .map(k -> k.replace(ONLINE_KEY + ":", ""))
//                .collect(Collectors.toSet());
//    }
//}

package com.example.group5.service;

import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OnlineUserService {

    private static final Set<String> onlineUsers = ConcurrentHashMap.newKeySet();

    public void userOnline(String email, String sessionId) {
        onlineUsers.add(email);
    }

    public void userOffline(String email, String sessionId) {
        onlineUsers.remove(email);
    }

    public boolean isOnline(String email) {
        return onlineUsers.contains(email);
    }

    public Set<String> getAllOnlineUsers() {
        return onlineUsers;
    }
}