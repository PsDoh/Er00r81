package com.psdoh.error422;

enum AnomalyPhase {
    NORMAL(0L),
    ANOMALY(10L * 60L * 1000L),
    CORRUPTION(25L * 60L * 1000L),
    NULL(45L * 60L * 1000L);

    private final long thresholdMillis;

    AnomalyPhase(long thresholdMillis) {
        this.thresholdMillis = thresholdMillis;
    }

    static AnomalyPhase fromElapsed(long elapsedMillis) {
        if (elapsedMillis >= NULL.thresholdMillis) return NULL;
        if (elapsedMillis >= CORRUPTION.thresholdMillis) return CORRUPTION;
        if (elapsedMillis >= ANOMALY.thresholdMillis) return ANOMALY;
        return NORMAL;
    }
}
