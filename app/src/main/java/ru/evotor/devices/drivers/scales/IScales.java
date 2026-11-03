package ru.evotor.devices.drivers.scales;

public interface IScales {

    Weight getWeight();

    /**
     * Обнулить показания весов
     */
    void zero();

    /**
     * Какие команды умеет этот экземпляр.
     * Реализация только заполняет результат и не вызывает сами команды.
     * Нет команды в результате — она не поддерживается.
     */
    CapabilityResult getCapabilities();

}
