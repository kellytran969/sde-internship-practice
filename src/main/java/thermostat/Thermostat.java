package thermostat;

public class Thermostat {
    private int currTemp;
    private int targetTemp;
    private int minTemp;
    private int maxTemp;
    private String mode;

    /**
     * @param currTemp the current temperature reading
     * @param targetTemp desired target temperature, must be between 16 and 35; otherwise default to closest allowed temperature
     * @param mode the operating mode, must be "off", "heating", "cooling"; otherwise default to "off"
     */
    public Thermostat(int currTemp, int targetTemp, String mode) {
        this.currTemp = currTemp;

        minTemp = 16;
        maxTemp = 35;
        if (targetTemp < minTemp) {
            this.targetTemp = minTemp;
        } else if (targetTemp > maxTemp) {
            this.targetTemp = maxTemp;
        } else {
            this.targetTemp = targetTemp;
        }
        
        if ("off".equals(mode) || "heating".equals(mode) || "cooling".equals(mode)) {
            this.mode = mode;
        } else {
            this.mode = "off";
        }
    }

    /**
     * Return current temperature.
     * 
     * @return current temp
     */
    public int getCurrTemp() {
        return currTemp;
    }

    /**
     * Return target temperature.
     * 
     * @return target temp
     */
    public int getTargetTemp() {
        return targetTemp;
    }

    /**
     * Return minimum temperature of thermostat.
     * 
     * @return min temp
     */
    public int getMinTemp() {
        return minTemp;
    }

    /**
     * Return maximum temperature of thermostat.
     * 
     * @return max temp
     */
    public int getMaxTemp() {
        return maxTemp;
    }

    /**
     * Return current mode of thermostat.
     * 
     * @return mode
     */
    public String getMode() {
        return mode;
    }

    /**
     * Decrease targetTemp by 1
     * 
     * @return true if decrease successfully and lower targetTemp by 1; 
     * false if targetTemp == minTemp, targetTemp stays unchanged
     */
    public boolean lowerTargetTemp() {
        if (targetTemp <= minTemp) {
            return false;
        } else {
            targetTemp -= 1;
            return true;
        }
    }

    /**
     * Increase targetTemp by 1
     * 
     * @return true if increase successfully and increase targetTemp by 1;
     * false if targetTemp == maxTemp, targetTemp statys unchanged
     */
    public boolean raiseTargetTemp() {
        if (targetTemp >= maxTemp) {
            return false;
        } else {
            targetTemp += 1;
            return true;
        }
    }

    /**
     * Apply new mode to current thermostat's mode.
     * 
     * @param newMode mode to apply
     * @return true if change mode successfully and change mode to new mode;
     * false if new mode is not "off", "heating" or "cooling", mode statys unchanged
     */
    public boolean changeMode(String newMode) {
        if ("off".equals(newMode) || "heating".equals(newMode) || "cooling".equals(newMode)) {
            mode = newMode;
            return true;
        } else {
            return false;
        }
    }

    /**
     * Return every state of thermostat.
     * 
     * @return current temp, target temp, min temp, max temp, current mode
     */
    public String status() {
        return "Current: " + currTemp + ", Target: " + targetTemp + ", Min: " + minTemp + ", Max: " + maxTemp + ", Mode: " + mode;
    }
}
