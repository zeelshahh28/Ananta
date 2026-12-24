package com.ananta;

import com.ananta.complex.LogisticMap;
import com.ananta.visualization.ScientificVisualization;
import java.nio.file.Path;

/** ANANTA command-line entry point and reproducible demonstration generator. */
public class AnantaApplication {
    public static void main(String[] args) throws Exception {
        System.out.println("==================================================");
        System.out.println("ANANTA — THE MATHEMATICS OF EXISTENCE");
        System.out.println("Scientific Computing Platform | Java " + Runtime.version());
        System.out.println("==================================================");
        System.out.println("Mathematics: foundational numerical engine available");
        System.out.println("Physics: mechanics, electromagnetism, thermodynamics, waves");
        System.out.println("Neuroscience: LIF and Hodgkin-Huxley neuron models");
        System.out.println("Quantum: finite states and infinite square well");
        System.out.println("Cosmos: Newtonian gravitational field and N-body integration");
        System.out.println("Complex systems: logistic map and Kuramoto oscillators");
        System.out.println("Visualization: SVG line charts, heatmaps and projected 3D scatter");
        if (args.length > 0 && args[0].equalsIgnoreCase("--demo")) {
            var series = LogisticMap.iterate(3.8, 0.2, 500);
            double[] x = new double[series.size()], y = new double[series.size()];
            for (int i=0;i<series.size();i++){x[i]=i;y[i]=series.get(i);}
            ScientificVisualization.writeLineChart(Path.of("output/visualizations/logistic-map.svg"),
                    "Logistic Map — r = 3.8", "Iteration", "State x[n]", x, y);
            System.out.println("Demo chart written to output/visualizations/logistic-map.svg");
        }
        System.out.println("ANANTA initialized.");
    }
}
