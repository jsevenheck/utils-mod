package io.github.jsevenheck.utilsmod.feature.compass;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CompassLayoutTest {

    @Test
    void selectsLayoutForMode() {
        assertSame(CompassLayout.DETAILED, CompassLayout.forMode(false));
        assertSame(CompassLayout.SIMPLE, CompassLayout.forMode(true));
    }

    @Test
    void simpleLayoutIsSmallerAndHidesTheDegreeScale() {
        assertTrue(CompassLayout.SIMPLE.width() < CompassLayout.DETAILED.width());
        assertTrue(CompassLayout.SIMPLE.barHeight() < CompassLayout.DETAILED.barHeight());
        assertFalse(CompassLayout.SIMPLE.showsDegreeScale());
        assertTrue(CompassLayout.DETAILED.showsDegreeScale());
    }

    @Test
    void bothLayoutsCoverTheSameAngularRange() {
        assertEquals(45.0f, CompassLayout.DETAILED.visibleHalfRangeDegrees());
        assertEquals(45.0f, CompassLayout.SIMPLE.visibleHalfRangeDegrees());
    }

    @Test
    void stripKeepsItsFullWidthAroundTheCentreColumn() {
        for (CompassLayout layout : new CompassLayout[] {CompassLayout.DETAILED, CompassLayout.SIMPLE}) {
            assertEquals(layout.width(), layout.rightX(200) - layout.leftX(200));
        }
        assertEquals(133, CompassLayout.SIMPLE.leftX(200));
        assertEquals(268, CompassLayout.SIMPLE.rightX(200));
    }

    @Test
    void scalesRelativeAnglesToPixels() {
        assertEquals(-90, CompassLayout.DETAILED.offsetX(-30.0f));
        assertEquals(-45, CompassLayout.SIMPLE.offsetX(-30.0f));
    }
}
