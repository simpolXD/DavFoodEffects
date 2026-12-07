package com.abyssaldominion.foodeffects.tracker;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConsumptionTrackerTest {

    @Test
    void staleScheduledTaskCannotConsumeTheNewerPendingContext() {
        ConsumptionTracker tracker = new ConsumptionTracker();
        UUID playerId = UUID.randomUUID();
        ConsumptionTracker.ConsumptionContext first = context(playerId, 100L);
        ConsumptionTracker.ConsumptionContext second = context(playerId, 100L);
        assertEquals(first, second, "fixture models two same-millisecond consumptions");

        tracker.register(first);
        tracker.register(second);

        assertFalse(tracker.consumeIfCurrent(playerId, first));
        assertSame(second, tracker.peek(playerId));
        assertTrue(tracker.consumeIfCurrent(playerId, second));
        assertEquals(0, tracker.size());
    }

    @Test
    void repeatedConsumptionAndDisconnectChurnDoesNotRetainContexts() {
        ConsumptionTracker tracker = new ConsumptionTracker();
        UUID[] players = new UUID[100];
        for (int i = 0; i < players.length; i++) players[i] = new UUID(0, i);

        for (int cycle = 0; cycle < 100; cycle++) {
            for (UUID player : players) {
                ConsumptionTracker.ConsumptionContext stale = context(player, cycle);
                ConsumptionTracker.ConsumptionContext current = context(player, cycle);
                tracker.register(stale);
                tracker.register(current);
                assertFalse(tracker.consumeIfCurrent(player, stale));
                if ((player.getLeastSignificantBits() & 1) == 0) {
                    tracker.clear(player);
                    assertFalse(tracker.consumeIfCurrent(player, current));
                } else {
                    assertTrue(tracker.consumeIfCurrent(player, current));
                }
            }
            assertEquals(0, tracker.size());
        }
    }

    private static ConsumptionTracker.ConsumptionContext context(UUID playerId, long createdAt) {
        return new ConsumptionTracker.ConsumptionContext(
            playerId, "APPLE", "", null, createdAt);
    }
}
