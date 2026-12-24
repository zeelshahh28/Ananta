package com.ananta;

import com.ananta.visualization.ScientificVisualization;
import org.junit.jupiter.api.Test;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class ScientificVisualizationTest {
    @Test void writesSvgLineChart() throws Exception {
        Path p=Files.createTempDirectory("ananta-svg").resolve("line.svg");
        ScientificVisualization.writeLineChart(p,"Test","x","y",new double[]{0,1,2},new double[]{0,1,4});
        String svg=Files.readString(p);
        assertTrue(svg.contains("<svg"));
        assertTrue(svg.contains("Test"));
        assertTrue(svg.contains("polyline"));
    }
    @Test void rejectsMismatchedSeries() {
        assertThrows(IllegalArgumentException.class,()->ScientificVisualization.writeLineChart(
            Path.of("unused.svg"),"bad","x","y",new double[]{0,1},new double[]{1}));
    }
}
