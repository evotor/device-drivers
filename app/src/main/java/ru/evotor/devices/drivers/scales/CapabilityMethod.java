package ru.evotor.devices.drivers.scales;

/**
 * Команды весов, поддержку которых сообщает драйвер.
 * {@link #id} — номер бита в {@link CapabilityResult}. Номер постоянный: после публикации его нельзя менять.
 */
public enum CapabilityMethod {

    GET_WEIGHT(0),
    ZERO(1);

    public final int id;

    CapabilityMethod(int id) {
        if (id < 0 || id > 63) {
            throw new IllegalArgumentException("id must be in 0..63");
        }
        this.id = id;
    }
}
