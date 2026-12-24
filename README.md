# ANANTA — The Mathematics of Existence

ANANTA is a Java 21 scientific-computing research platform for exploring mathematical models across physics, computational neuroscience, quantum mechanics, cosmology and complex systems.

## Quick start

Requirements: Java 21 and Maven 3.9+.

```bash
mvn clean test
mvn package
mvn exec:java -Dexec.mainClass=com.ananta.AnantaApplication
```

Generate an example scientific SVG chart:

```bash
mvn exec:java -Dexec.mainClass=com.ananta.AnantaApplication -Dexec.args="--demo"
```

The demo writes `output/visualizations/logistic-map.svg`.

## Included foundations

- **Mathematics:** vectors, matrices, matrix decompositions, complex numbers, quaternions, coordinate transforms, numerical integration, scalar and coupled ODE solvers, finite differences, descriptive statistics, rank-three tensors, DFT, probability distributions, Monte Carlo integration and a 1D heat-equation solver.
- **Physics:** Newtonian N-body mechanics, Coulomb electric fields, ideal-gas thermodynamics and travelling waves.
- **Computational neuroscience:** leaky integrate-and-fire neuron, Hodgkin-Huxley membrane dynamics and exponential synapses.
- **Quantum mechanics:** finite-dimensional pure states and the one-dimensional infinite square well.
- **Cosmology:** Newtonian gravitational-field calculations and N-body foundations.
- **Complex systems:** logistic map and all-to-all Kuramoto phase oscillators.
- **Visualization:** dependency-free SVG line charts, heatmaps and projected 3D scatter plots.

## Project structure

```text
src/main/java/com/ananta/
  math/             reusable mathematics
  physics/          classical physics models
  brain/            computational neuroscience models
  quantum/          quantum state and wavefunction models
  cosmos/           gravitational and astrophysical foundations
  complex/          nonlinear and collective dynamics
  visualization/    scientific SVG rendering
src/test/java/com/ananta/
  automated JUnit tests
docs/
  ANANTA_MASTER_REPORT.md
```

## Scientific status

This is a research-oriented software baseline, not a claim that every discipline is complete or that every model has been scientifically validated. Tests check software behavior and selected analytical properties. Research use requires dimensional checks, convergence studies, comparison with published reference cases, error analysis and independent validation.

## Units and assumptions

Each model documents its unit convention. In particular, N-body mechanics uses SI units; the Hodgkin-Huxley implementation uses mV, ms and microA/cm²; the ideal-gas model uses SI units. Do not mix unit systems without explicit conversion.

## Git workflow

```bash
mvn clean test
git status
git diff --check
git add .
git commit -m "Describe the scientific module added"
git push origin main
```

ANANTA — The Mathematics of Existence.
