package ru.evotor.devices.drivers.scales;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.HashSet;
import java.util.Set;

/**
 * Набор команд, которые умеет экземпляр весов.
 * На провод уходит один long: бит с номером {@link CapabilityMethod#id} означает, что команда поддерживается.
 * Реализация драйвера только заполняет набор и не вызывает сами команды.
 */
public class CapabilityResult implements Parcelable {

    private final HashSet<CapabilityMethod> methods = new HashSet<CapabilityMethod>();

    public void add(CapabilityMethod method) {
        if (method == null) {
            throw new IllegalArgumentException("method == null");
        }
        methods.add(method);
    }

    public boolean supports(CapabilityMethod method) {
        return method != null && methods.contains(method);
    }

    public Set<CapabilityMethod> getCapabilityMethods() {
        return new HashSet<CapabilityMethod>(methods);
    }

    public static final Creator<CapabilityResult> CREATOR = new Creator<CapabilityResult>() {
        @Override
        public CapabilityResult createFromParcel(Parcel in) {
            long source = in.readLong();
            CapabilityResult result = new CapabilityResult();
            for (CapabilityMethod method : CapabilityMethod.values()) {
                if ((source & (1L << method.id)) != 0L) {
                    result.add(method);
                }
            }
            return result;
        }

        @Override
        public CapabilityResult[] newArray(int size) {
            return new CapabilityResult[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        long bits = 0L;
        for (CapabilityMethod method : methods) {
            bits |= 1L << method.id;
        }
        dest.writeLong(bits);
    }
}
