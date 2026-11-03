package ru.evotor.devices.drivers;

import android.bluetooth.BluetoothDevice;
import android.hardware.usb.UsbDevice;
import ru.evotor.devices.drivers.scales.CapabilityResult;
import ru.evotor.devices.drivers.scales.Weight;

interface IScalesDriverService {

	/**
	* Получить вес и прочие характеристики
	*
    * @param instanceId    - номер экзмпляра драйвера
	*/
    Weight getWeight(int instanceId) = 1;

	/**
	* Обнулить показания весов
	*
    * @param instanceId    - номер экзмпляра драйвера
	*/
    void zero(int instanceId) = 2;

	/**
	* Какие команды умеет этот экземпляр.
	* Реализация не вызывает сами команды.
	* В результате только поддерживаемые команды.
	* Нет команды в множестве — она не поддерживается.
	*
    * @param instanceId    - номер экзмпляра драйвера
	*/
    CapabilityResult getCapabilities(int instanceId) = 3;

}
