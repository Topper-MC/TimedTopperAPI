package me.hsgamer.timedtopper.api.event;

import me.hsgamer.timedtopper.api.data.TimedData;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * The event when a holder resets its entries
 */
public class HolderResetEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();
    private final String holder;
    private final List<Map.Entry<UUID, TimedData>> top;

    public HolderResetEvent(String holder, List<Map.Entry<UUID, TimedData>> top) {
        this.holder = holder;
        this.top = top;
    }

    public HolderResetEvent(boolean isAsync, String holder, List<Map.Entry<UUID, TimedData>> top) {
        super(isAsync);
        this.holder = holder;
        this.top = top;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }

    /**
     * Get the name of the holder
     *
     * @return the name of the holder
     */
    public String getHolder() {
        return holder;
    }

    /**
     * Get the list of the entries, ordered by the difference of the data
     *
     * @return the entries
     */
    public List<Map.Entry<UUID, TimedData>> getTop() {
        return top;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }
}
