package happy_snack_supermarket;

import java.time.Duration;
import java.time.LocalTime;

class OperatingHours {
    private LocalTime openingTime;
    private LocalTime closingTime;

    public OperatingHours(LocalTime opening, LocalTime closing) {
        this.openingTime = opening;
        this.closingTime = closing;
    }

    public boolean isOpenNow() {
        LocalTime now = LocalTime.now();
        return !now.isBefore(openingTime) && !now.isAfter(closingTime);
    }

    public Duration getWorkingHours() {
        return Duration.between(openingTime, closingTime);
    }

    @Override
    public String toString() {
        return openingTime + " to " + closingTime + " (Currently " + (isOpenNow() ? "OPEN" : "CLOSED") + ")";
    }
}

