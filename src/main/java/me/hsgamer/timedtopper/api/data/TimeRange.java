package me.hsgamer.timedtopper.api.data;

/**
 * The time range of the holder
 */
public interface TimeRange {
    /**
     * Get the Unix timestamp in milliseconds of the start time
     *
     * @return the start time
     */
    long startTime();

    /**
     * Get the Unix timestamp in milliseconds of the end time
     *
     * @return the end time
     */
    long endTime();
}
