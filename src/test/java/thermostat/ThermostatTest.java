package thermostat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ThermostatTest {
    private Thermostat today1;
    private Thermostat today2;
    private Thermostat today3;

    @BeforeEach 
    void setUp() {
        today1 = new Thermostat(28, 33, "off");
        today2 = new Thermostat(16, 15, "cooling");
        today3 = new Thermostat(34, 38, "fan");
    }

    @Test 
    void constructorStoresValidValues() {
        assertEquals(28, today1.getCurrTemp());
        assertEquals(33, today1.getTargetTemp());
        assertEquals(16, today1.getMinTemp());
        assertEquals(35, today1.getMaxTemp());
        assertEquals("off", today1.getMode());
    }

    @Test 
    void constructorClampLowerTarget() {
        assertEquals(16, today2.getTargetTemp());
        assertEquals("cooling", today2.getMode());
    }

    @Test 
    void constructorClampHigherTarget() {
        assertEquals(35, today3.getTargetTemp());
        assertEquals("off", today3.getMode());
    }

    @Test 
    void lowerTargetSucceeds() {
        assertTrue(today1.lowerTargetTemp());
        assertEquals(32, today1.getTargetTemp());
    }

    @Test 
    void lowerTargetFails() {
        assertFalse(today2.lowerTargetTemp());
        assertEquals(16, today2.getTargetTemp());
    }

    @Test 
    void raiseTargetSucceeds() {
        assertTrue(today1.raiseTargetTemp());
        assertEquals(34, today1.getTargetTemp());
    }

    @Test 
    void raiseTargetFails() {
        assertFalse(today3.raiseTargetTemp());
        assertEquals(35, today3.getTargetTemp());
    }

    @Test 
    void changeModeSucceeds() {
        assertTrue(today1.changeMode("heating"));
        assertEquals("heating", today1.getMode());
    }

    @Test 
    void changeModeFails() {
        assertFalse(today2.changeMode("fan"));
        assertEquals("cooling", today2.getMode());
    }

    @Test 
    void statusReturnsSummary() {
        assertEquals("Current: 28, Target: 33, Min: 16, Max: 35, Mode: off", today1.status());
    }
}