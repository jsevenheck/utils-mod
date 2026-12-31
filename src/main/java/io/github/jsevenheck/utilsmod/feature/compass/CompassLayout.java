package io.github.jsevenheck.utilsmod.feature.compass;

/**
 * Dimensions of the compass strip for one display mode. Both modes cover the same angular range, so
 * switching modes never changes which directions or waypoints are in view.
 *
 * @param width            strip width in GUI pixels
 * @param barHeight        strip height in GUI pixels
 * @param pixelsPerDegree  horizontal scale
 * @param labelOffsetY     text offset from the top of the strip
 * @param showsDegreeScale whether heading ticks and degree numbers are drawn
 */
public record CompassLayout(int width, int barHeight, float pixelsPerDegree, int labelOffsetY,
        boolean showsDegreeScale) {

    /** Full strip with heading ticks and degree numbers. */
    public static final CompassLayout DETAILED = new CompassLayout(270, 13, 3.0f, 1, true);

    /** Half-width strip showing only the direction letters. */
    public static final CompassLayout SIMPLE = new CompassLayout(135, 11, 1.5f, 2, false);

    public static CompassLayout forMode(boolean simple) {
        return simple ? SIMPLE : DETAILED;
    }

    /** First pixel column of the strip when centred on {@code centerX}. */
    public int leftX(int centerX) {
        return centerX - width / 2;
    }

    /** Pixel column just past the strip, so that odd widths keep their full size. */
    public int rightX(int centerX) {
        return leftX(centerX) + width;
    }

    public float visibleHalfRangeDegrees() {
        return width / 2.0f / pixelsPerDegree;
    }

    /** Horizontal pixel offset from the strip's centre for a signed angle relative to the heading. */
    public int offsetX(float relativeDegrees) {
        return Math.round(relativeDegrees * pixelsPerDegree);
    }
}
