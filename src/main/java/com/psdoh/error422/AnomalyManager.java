package com.psdoh.error422;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

final class AnomalyManager {
    private static final Map<UUID, Session> SESSIONS = new ConcurrentHashMap<>();

    private AnomalyManager() {}

    static void tick(ServerPlayer player) {
        long now = System.currentTimeMillis();
        Session session = SESSIONS.computeIfAbsent(player.getUUID(), ignored -> new Session(now));
        session.phase = AnomalyPhase.fromElapsed(now - session.startedAt);

        if (now >= session.nextEventAt) {
            sendAnomaly(player, session.phase);
            session.nextEventAt = now + nextDelay(session.phase);
        }
    }

    static void remove(UUID playerId) {
        SESSIONS.remove(playerId);
    }

    private static long nextDelay(AnomalyPhase phase) {
        long minSeconds;
        long maxSeconds;

        switch (phase) {
            case NORMAL -> {
                minSeconds = 150;
                maxSeconds = 240;
            }
            case ANOMALY -> {
                minSeconds = 100;
                maxSeconds = 180;
            }
            case CORRUPTION -> {
                minSeconds = 65;
                maxSeconds = 125;
            }
            case NULL -> {
                minSeconds = 40;
                maxSeconds = 90;
            }
            default -> {
                minSeconds = 180;
                maxSeconds = 240;
            }
        }

        return ThreadLocalRandom.current().nextLong(minSeconds, maxSeconds + 1) * 1000L;
    }

    private static void sendAnomaly(ServerPlayer player, AnomalyPhase phase) {
        String[] messages = switch (phase) {
            case NORMAL -> new String[] {
                "Did you hear that?",
                "Something feels slightly out of place.",
                "The world is quiet today."
            };
            case ANOMALY -> new String[] {
                "[system] A chunk was loaded twice.",
                "[system] There is nothing behind you.",
                "[system] Your position could not be verified.",
                "[system] A sound came from an unloaded area."
            };
            case CORRUPTION -> new String[] {
                "[ERROR] World data mismatch.",
                "[ERROR] One block has been remembered incorrectly.",
                "[ERROR] The server is receiving an old signal.",
                "[ERROR] Do not trust the last message."
            };
            case NULL -> new String[] {
                "[NULL] INSTANCE NOT FOUND.",
                "[NULL] Are you still there?",
                "[NULL] This session has no recorded beginning.",
                "[NULL] The world is waiting for an answer."
            };
        };

        String message = messages[ThreadLocalRandom.current().nextInt(messages.length)];
        player.sendSystemMessage(Component.literal(message).withStyle(ChatFormatting.DARK_GRAY));
    }

    private static final class Session {
        private final long startedAt;
        private long nextEventAt;
        private AnomalyPhase phase = AnomalyPhase.NORMAL;

        private Session(long now) {
            this.startedAt = now;
            this.nextEventAt = now + nextDelay(AnomalyPhase.NORMAL);
        }
    }
}
