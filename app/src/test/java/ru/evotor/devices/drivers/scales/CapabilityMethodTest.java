package ru.evotor.devices.drivers.scales;

import org.junit.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class CapabilityMethodTest {

    @Test
    public void idsAreUniqueAndStable() {
        assertEquals(0, CapabilityMethod.GET_WEIGHT.id);
        assertEquals(1, CapabilityMethod.ZERO.id);

        Set<Integer> ids = new HashSet<Integer>();
        for (CapabilityMethod method : CapabilityMethod.values()) {
            assertTrue("duplicate id " + method.id, ids.add(method.id));
            assertTrue(method.id >= 0 && method.id <= 63);
        }
    }
}
