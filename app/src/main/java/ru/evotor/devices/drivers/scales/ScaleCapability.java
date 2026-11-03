package ru.evotor.devices.drivers.scales;

/**
 * Ключи карты {@link IScales#getCapabilities()}.
 * Это строки контракта между драйвером и клиентом, а не имена Java-методов.
 * Нет ключа — команда не поддерживается.
 */
public final class ScaleCapability {

    /**
     * Обнуление показаний. Проверка поддержки не вызывает {@link IScales#zero()}.
     */
    public static final String ZERO = "zero";

    private ScaleCapability() {
    }
}
