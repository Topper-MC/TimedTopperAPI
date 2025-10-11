package me.hsgamer.timedtopper.api.data;

/**
 * The data of an entry
 */
public interface TimedData {
    /**
     * Get the initial value
     *
     * @return the initial value
     */
    double initial();

    /**
     * Get the current value
     *
     * @return the current value
     */
    double current();

    /**
     * Get the Unix timestamp in milliseconds of the last update
     *
     * @return the timestamp
     */
    long timestamp();

    /**
     * Get the difference between the initial value and the current value
     *
     * @return the difference
     */
    double diff();
}
