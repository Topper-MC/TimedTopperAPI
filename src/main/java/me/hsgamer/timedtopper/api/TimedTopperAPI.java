package me.hsgamer.timedtopper.api;

import me.hsgamer.timedtopper.api.data.TimeRange;
import me.hsgamer.timedtopper.api.data.TimedData;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/**
 * The API of TimedTopper
 */
public interface TimedTopperAPI {
    /**
     * The reference of the instance of the API
     */
    AtomicReference<TimedTopperAPI> INSTANCE = new AtomicReference<>();

    /**
     * Get the instance of the API
     *
     * @return the instance of the API
     */
    static TimedTopperAPI getInstance() {
        TimedTopperAPI api = INSTANCE.get();
        if (api == null) {
            throw new IllegalStateException("TimedTopper API is not initialized!");
        }
        return api;
    }

    /**
     * Get the name of the available holders
     *
     * @return the holder names
     */
    Collection<String> getHolders();

    /**
     * Check if the holder exists
     *
     * @param holder the holder
     * @return true if it does
     */
    boolean hasHolder(String holder);

    /**
     * Get the data of the holder
     *
     * @param holder the holder
     * @return the data
     */
    Map<UUID, TimedData> getData(String holder);

    /**
     * Get the data of a unique id in the holder
     *
     * @param holder the holder
     * @param uuid   the unique id
     * @return the data, or empty if the id doesn't exist
     * @throws NullPointerException if the holder doesn't exist
     */
    Optional<TimedData> getData(String holder, UUID uuid);

    /**
     * Get the time range of the holder
     *
     * @param holder the holder
     * @return the time range
     * @throws NullPointerException if the holder doesn't exist
     */
    TimeRange getTimeRange(String holder);
}
