
package com.example.areaoftriangle;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AreaOfTriangleTest {

    @Test
    public void testCalculateArea() {
        AreaOfTriangle triangle = new AreaOfTriangle();

        double result = triangle.calculateArea(10, 5);

        assertEquals(25.0, result, 0.001);
    }

    @Test
    public void testZeroHeight() {
        AreaOfTriangle triangle = new AreaOfTriangle();

        double result = triangle.calculateArea(10, 0);

        assertEquals(0.0, result, 0.001);
    }
}
