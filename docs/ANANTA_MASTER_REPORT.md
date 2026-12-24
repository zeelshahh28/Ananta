# ANANTA — The Mathematics of Existence
## Master Technical and Research Report

## 1. Vision

ANANTA is an interdisciplinary Java scientific-computing platform for implementing and investigating mathematical models across mathematics, physics, computational neuroscience, quantum mechanics, cosmology and complex systems.

Central research question:

> Can fundamentally different physical and biological systems exhibit similar network topology, mathematical structures and statistical properties?

Observed similarity is a hypothesis generator; it does not establish a shared physical mechanism.

## 2. Engineering principles

- Java 21 and Maven as the primary implementation platform.
- Reusable mathematical primitives separated from domain models.
- JUnit 5 tests for mathematical and software behavior.
- Explicit units, assumptions, parameter ranges and limitations.
- Numerical convergence and error analysis before scientific interpretation.
- Preserve negative results and model limitations.
- Maintain the distinction between implemented, tested, numerically validated and scientifically validated.

## 3. Existing mathematical foundation retained

The supplied project already contained these mathematical classes and corresponding tests:

- Vector3, Matrix3 and Matrix4.
- CoordinateTransforms and Quaternion.
- EigenDecomposition.
- ComplexNumber.
- NumericalIntegration.
- ODESolver and ODESystemSolver.
- MatrixDecompositions (LU, Cholesky and rank).
- AdvancedMatrixDecomposition (Householder QR and an SVD approach based on eigenanalysis of A-transpose-A).

The A-transpose-A SVD route squares the condition number and can lose accuracy for ill-conditioned matrices. It is a preliminary implementation, not a replacement for a robust bidiagonalization-based SVD.

## 4. Added scientific domains

### 4.1 Computational neuroscience

- Leaky integrate-and-fire neuron with exponential membrane integration.
- Hodgkin-Huxley membrane model with voltage-gated sodium, potassium and leak currents, integrated using RK4.
- Exponential conductance-based synapse.

Hodgkin-Huxley units: voltage in mV, time in ms, current density in microA/cm². The model uses the classical squid-axon parameterization. It is a single-compartment model and does not represent morphology, spatial cable effects or stochastic channel noise.

### 4.2 Classical physics

- Newtonian point-mass particle model.
- N-body gravitational integration using velocity Verlet.
- Coulomb electric field from point charges.
- Ideal-gas equation of state.
- One-dimensional travelling sinusoidal wave.

N-body mechanics uses SI units. Softening is available to regularize close encounters; its value changes the physical/numerical model and must be reported.

### 4.3 Quantum mechanics

- Finite-dimensional pure state with complex probability amplitudes.
- Probability calculation and normalization.
- One-dimensional infinite square-well stationary wavefunctions and energy eigenvalues.

The quantum package is an introductory foundation. It does not yet provide a general-purpose time-dependent Schrödinger PDE solver, arbitrary Hamiltonian eigensolver or open-system dynamics.

### 4.4 Cosmology and gravity

- Newtonian gravitational acceleration field.
- N-body gravitational integration foundation.

Relativistic cosmology, expanding-universe integration, dark matter phenomenology, hydrodynamics and large-scale structure generation remain future modules.

### 4.5 Complex systems

- Logistic map.
- All-to-all Kuramoto phase oscillator model.
- Kuramoto synchronization order parameter.

The current Kuramoto integrator is explicit Euler; time-step convergence should be studied before interpreting long-time dynamics.

### 4.6 Mathematical analysis

- Central finite-difference first and second derivatives.
- Descriptive sample mean, sample variance, standard deviation and median.

## 5. Visualization foundation

A dependency-free SVG renderer is included for:
- Scientific line charts.
- Matrix/scalar heatmaps.
- Projected 3D scatter plots.

SVG is resolution-independent and can be opened in a browser or vector editor. The 3D scatter renderer is a projection for inspection, not a full interactive 3D renderer. Future visualization work should add interactive camera controls, mesh rendering, particle animation, field volumes, network layouts and export formats such as VTK/VTU/CSV.

## 6. Validation plan

For each numerical model:

1. Unit and dimensional analysis.
2. Analytical limiting-case tests.
3. Step-size or grid-refinement convergence tests.
4. Conservation-law checks where applicable.
5. Comparison with published benchmark problems or trusted independent implementations.
6. Sensitivity analysis and uncertainty reporting.
7. Reproducible experiment configuration and result export.

A passing JUnit suite alone is not scientific validation.

## 7. Status classification

- **Implemented:** source code exists.
- **Tested:** automated tests pass in the stated environment.
- **Numerically validated:** convergence and reference comparisons have been completed.
- **Scientifically validated:** assumptions, evidence, limitations and independent reproducibility have been reviewed.

The added models are implemented with focused tests. The archive itself must be built and tested on the user's Java/Maven environment before describing the full build as passing. Numerical and scientific validation remains ongoing.

## 8. Planned next research modules

- Tensor algebra and automatic differentiation.
- Probability distributions, Monte Carlo and stochastic differential equations.
- PDE solvers: finite difference and finite volume methods.
- Fourier transforms and spectral methods.
- Optimization and parameter estimation.
- Hodgkin-Huxley network simulations, synaptic plasticity and spatial neural models.
- Hamiltonian mechanics, electromagnetism and fluid dynamics.
- General quantum Hamiltonians and time-dependent Schrödinger solvers.
- Orbital mechanics, cosmological expansion and scalable N-body methods.
- Graph theory, random networks, percolation and spectral graph analysis.
- Interactive 2D/3D visualization and scientific dashboards.

## 9. Development record

This archive is a consolidated development baseline built from the user's supplied ANANTA project. Existing source and tests were retained; build output and macOS metadata were omitted. New domain packages and focused tests were added. Git history was retained in the project archive; the user should review the resulting working tree and commit the new milestone after local verification.


## 10. Advanced mathematics milestone (v1.2)

Added:
- `Tensor3`: dense rank-three tensor storage, shape-safe addition, scaling and Frobenius norm.
- `FourierTransform`: direct DFT and inverse DFT for complex samples (O(N^2)).
- `ProbabilityDistributions`: normal PDF/CDF approximation, uniform PDF/CDF and Bernoulli PMF.
- `MonteCarloIntegration`: seeded reproducible one-dimensional Monte Carlo estimate with standard error.
- `HeatEquation1D`: explicit FTCS finite-difference solver for the one-dimensional heat equation with a stability guard.

Limitations:
- The DFT is direct O(N^2), not an FFT.
- The normal CDF uses a polynomial approximation and is not intended for extreme-tail precision.
- Monte Carlo integration is one-dimensional and assumes uniform sampling over a finite interval.
- The heat solver is explicit, one-dimensional and limited by its FTCS stability condition.
- Tensor3 is a dense rank-three container, not a complete tensor algebra or coordinate-covariant tensor framework.

Focused JUnit tests were added for tensor behavior, Fourier round-trips, probability functions, deterministic Monte Carlo estimates and heat-equation boundary/stability behavior. Local test execution is required before marking this milestone tested.
